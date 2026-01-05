package com.html2json.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * Represents a parsed HTML element with its structure and content
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParsedElement {
    
    private String type; // "table", "heading", "paragraph", "list", etc.
    private String tag;  // Original HTML tag (h1, p, table, etc.)
    private Object content; // Can be String, List, Map depending on element type
    private Map<String, String> attributes; // Optional HTML attributes
    private List<ParsedElement> children; // For nested elements
}