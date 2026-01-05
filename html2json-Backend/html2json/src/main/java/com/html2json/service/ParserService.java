package com.html2json.service;

import com.html2json.model.ParsedElement;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Rule-based HTML parser using Jsoup
 * Handles tables, headings, paragraphs, lists, and other common HTML elements
 */
@Service
public class ParserService {
    
    /**
     * Parse HTML and convert to structured data
     * @param html Raw HTML string
     * @return List of parsed elements
     */
    public List<ParsedElement> parseHtml(String html) {
        if (html == null || html.trim().isEmpty()) {
            throw new IllegalArgumentException("HTML content cannot be empty");
        }
        
        Document doc = Jsoup.parse(html);
        List<ParsedElement> elements = new ArrayList<>();
        
        // Parse body content
        Element body = doc.body();
        Elements children = body.children();
        
        for (Element child : children) {
            ParsedElement parsed = parseElement(child);
            if (parsed != null) {
                elements.add(parsed);
            }
        }
        
        return elements;
    }
    
    /**
     * Parse individual HTML element
     */
    private ParsedElement parseElement(Element element) {
        String tagName = element.tagName().toLowerCase();
        
        return switch (tagName) {
            case "table" -> parseTable(element);
            case "h1", "h2", "h3", "h4", "h5", "h6" -> parseHeading(element);
            case "p" -> parseParagraph(element);
            case "ul", "ol" -> parseList(element);
            case "div", "section", "article" -> parseContainer(element);
            default -> parseGenericElement(element);
        };
    }
    
    /**
     * Parse HTML table into structured format
     * Returns table with headers and rows
     */
    private ParsedElement parseTable(Element table) {
        Map<String, Object> tableData = new LinkedHashMap<>();
        List<String> headers = new ArrayList<>();
        List<Map<String, String>> rows = new ArrayList<>();
        
        // Extract headers
        Elements headerCells = table.select("thead tr th, thead tr td, tbody tr:first-child th");
        if (!headerCells.isEmpty()) {
            headers = headerCells.stream()
                    .map(Element::text)
                    .collect(Collectors.toList());
        }
        
        // If no headers found, generate default ones
        Elements firstRow = table.select("tbody tr:first-child td, tr:first-child td");
        if (headers.isEmpty() && !firstRow.isEmpty()) {
            for (int i = 0; i < firstRow.size(); i++) {
                headers.add("Column" + (i + 1));
            }
        }
        
        // Extract rows
        Elements rowElements = table.select("tbody tr, tr");
        boolean skipFirst = !table.select("thead").isEmpty() || 
                           !table.select("tbody tr:first-child th").isEmpty();
        
        int startIdx = skipFirst ? 1 : 0;
        for (int i = startIdx; i < rowElements.size(); i++) {
            Element row = rowElements.get(i);
            Elements cells = row.select("td, th");
            
            if (!cells.isEmpty()) {
                Map<String, String> rowData = new LinkedHashMap<>();
                for (int j = 0; j < cells.size() && j < headers.size(); j++) {
                    rowData.put(headers.get(j), cells.get(j).text());
                }
                rows.add(rowData);
            }
        }
        
        tableData.put("headers", headers);
        tableData.put("rows", rows);
        tableData.put("rowCount", rows.size());
        tableData.put("columnCount", headers.size());
        
        return ParsedElement.builder()
                .type("table")
                .tag("table")
                .content(tableData)
                .attributes(extractAttributes(table))
                .build();
    }
    
    /**
     * Parse heading elements (h1-h6)
     */
    private ParsedElement parseHeading(Element heading) {
        return ParsedElement.builder()
                .type("heading")
                .tag(heading.tagName())
                .content(heading.text())
                .attributes(extractAttributes(heading))
                .build();
    }
    
    /**
     * Parse paragraph elements
     */
    private ParsedElement parseParagraph(Element paragraph) {
        return ParsedElement.builder()
                .type("paragraph")
                .tag("p")
                .content(paragraph.text())
                .attributes(extractAttributes(paragraph))
                .build();
    }
    
    /**
     * Parse list elements (ul/ol)
     */
    private ParsedElement parseList(Element list) {
        List<String> items = list.select("li").stream()
                .map(Element::text)
                .collect(Collectors.toList());
        
        String listType = list.tagName().equals("ol") ? "ordered" : "unordered";
        
        return ParsedElement.builder()
                .type("list")
                .tag(list.tagName())
                .content(Map.of(
                    "type", listType,
                    "items", items
                ))
                .attributes(extractAttributes(list))
                .build();
    }
    
    /**
     * Parse container elements (div, section, article)
     */
    private ParsedElement parseContainer(Element container) {
        List<ParsedElement> children = new ArrayList<>();
        
        for (Element child : container.children()) {
            ParsedElement parsed = parseElement(child);
            if (parsed != null) {
                children.add(parsed);
            }
        }
        
        return ParsedElement.builder()
                .type("container")
                .tag(container.tagName())
                .content(container.ownText()) // Only direct text
                .children(children)
                .attributes(extractAttributes(container))
                .build();
    }
    
    /**
     * Parse generic elements
     */
    private ParsedElement parseGenericElement(Element element) {
        return ParsedElement.builder()
                .type("element")
                .tag(element.tagName())
                .content(element.text())
                .attributes(extractAttributes(element))
                .build();
    }
    
    /**
     * Extract HTML attributes from element
     */
    private Map<String, String> extractAttributes(Element element) {
        Map<String, String> attrs = new LinkedHashMap<>();
        element.attributes().forEach(attr -> 
            attrs.put(attr.getKey(), attr.getValue())
        );
        return attrs.isEmpty() ? null : attrs;
    }
    
    /**
     * Convert parsed elements to plain text
     */
    public String convertToText(List<ParsedElement> elements) {
        StringBuilder text = new StringBuilder();
        
        for (ParsedElement element : elements) {
            text.append(elementToText(element)).append("\n\n");
        }
        
        return text.toString().trim();
    }
    
    private String elementToText(ParsedElement element) {
        return switch (element.getType()) {
            case "table" -> tableToText(element);
            case "heading" -> element.getContent().toString();
            case "paragraph" -> element.getContent().toString();
            case "list" -> listToText(element);
            case "container" -> containerToText(element);
            default -> element.getContent() != null ? element.getContent().toString() : "";
        };
    }
    
    private String tableToText(ParsedElement table) {
        @SuppressWarnings("unchecked")
        Map<String, Object> tableData = (Map<String, Object>) table.getContent();
        @SuppressWarnings("unchecked")
        List<String> headers = (List<String>) tableData.get("headers");
        @SuppressWarnings("unchecked")
        List<Map<String, String>> rows = (List<Map<String, String>>) tableData.get("rows");
        
        StringBuilder text = new StringBuilder();
        text.append(String.join(" | ", headers)).append("\n");
        
        for (Map<String, String> row : rows) {
            text.append(String.join(" | ", row.values())).append("\n");
        }
        
        return text.toString();
    }
    
    private String listToText(ParsedElement list) {
        @SuppressWarnings("unchecked")
        Map<String, Object> listData = (Map<String, Object>) list.getContent();
        @SuppressWarnings("unchecked")
        List<String> items = (List<String>) listData.get("items");
        
        return String.join("\n", items);
    }
    
    private String containerToText(ParsedElement container) {
        StringBuilder text = new StringBuilder();
        if (container.getContent() != null) {
            text.append(container.getContent().toString()).append("\n");
        }
        if (container.getChildren() != null) {
            for (ParsedElement child : container.getChildren()) {
                text.append(elementToText(child)).append("\n");
            }
        }
        return text.toString();
    }
    
    /**
     * Convert parsed elements to Markdown
     */
    public String convertToMarkdown(List<ParsedElement> elements) {
        StringBuilder markdown = new StringBuilder();
        
        for (ParsedElement element : elements) {
            markdown.append(elementToMarkdown(element)).append("\n\n");
        }
        
        return markdown.toString().trim();
    }
    
    private String elementToMarkdown(ParsedElement element) {
        return switch (element.getType()) {
            case "table" -> tableToMarkdown(element);
            case "heading" -> headingToMarkdown(element);
            case "paragraph" -> element.getContent().toString();
            case "list" -> listToMarkdown(element);
            case "container" -> containerToMarkdown(element);
            default -> element.getContent() != null ? element.getContent().toString() : "";
        };
    }
    
    private String tableToMarkdown(ParsedElement table) {
        @SuppressWarnings("unchecked")
        Map<String, Object> tableData = (Map<String, Object>) table.getContent();
        @SuppressWarnings("unchecked")
        List<String> headers = (List<String>) tableData.get("headers");
        @SuppressWarnings("unchecked")
        List<Map<String, String>> rows = (List<Map<String, String>>) tableData.get("rows");
        
        StringBuilder markdown = new StringBuilder();
        
        // Header row
        markdown.append("| ").append(String.join(" | ", headers)).append(" |\n");
        
        // Separator row
        markdown.append("|");
        for (int i = 0; i < headers.size(); i++) {
            markdown.append(" --- |");
        }
        markdown.append("\n");
        
        // Data rows
        for (Map<String, String> row : rows) {
            markdown.append("| ").append(String.join(" | ", row.values())).append(" |\n");
        }
        
        return markdown.toString();
    }
    
    private String headingToMarkdown(ParsedElement heading) {
        int level = Integer.parseInt(heading.getTag().substring(1));
        return "#".repeat(level) + " " + heading.getContent().toString();
    }
    
    private String listToMarkdown(ParsedElement list) {
        @SuppressWarnings("unchecked")
        Map<String, Object> listData = (Map<String, Object>) list.getContent();
        @SuppressWarnings("unchecked")
        List<String> items = (List<String>) listData.get("items");
        String type = (String) listData.get("type");
        
        StringBuilder markdown = new StringBuilder();
        for (int i = 0; i < items.size(); i++) {
            if (type.equals("ordered")) {
                markdown.append(i + 1).append(". ");
            } else {
                markdown.append("- ");
            }
            markdown.append(items.get(i)).append("\n");
        }
        
        return markdown.toString();
    }
    
    private String containerToMarkdown(ParsedElement container) {
        StringBuilder markdown = new StringBuilder();
        if (container.getContent() != null && !container.getContent().toString().isEmpty()) {
            markdown.append(container.getContent().toString()).append("\n\n");
        }
        if (container.getChildren() != null) {
            for (ParsedElement child : container.getChildren()) {
                markdown.append(elementToMarkdown(child)).append("\n\n");
            }
        }
        return markdown.toString();
    }
}