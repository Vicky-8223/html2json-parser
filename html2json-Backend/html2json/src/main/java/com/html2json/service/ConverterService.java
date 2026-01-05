package com.html2json.service;

import com.html2json.model.ParsedElement;
import com.html2json.model.dto.ConvertResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service to handle HTML conversion to different formats
 * Coordinates between ParserService and format converters
 */
@Service
@RequiredArgsConstructor
public class ConverterService {
    
    private final ParserService parserService;
    
    // TODO: AI Integration Point
    // Future: Inject AIService here for AI-powered parsing
    // private final AIService aiService;
    
    /**
     * Convert HTML to specified format using rule-based parsing
     * @param html Raw HTML content
     * @param format Target format (json, text, markdown)
     * @return ConvertResponse with converted data
     */
    public ConvertResponse convert(String html, String format) {
        try {
            // Parse HTML using Jsoup-based rule parser
            List<ParsedElement> parsedElements = parserService.parseHtml(html);
            
            // Convert to requested format
            Object result = switch (format.toLowerCase()) {
                case "json" -> parsedElements; // Return parsed structure as JSON
                case "text" -> parserService.convertToText(parsedElements);
                case "markdown" -> parserService.convertToMarkdown(parsedElements);
                default -> throw new IllegalArgumentException("Unsupported format: " + format);
            };
            
            return ConvertResponse.builder()
                    .success(true)
                    .format(format.toLowerCase())
                    .data(result)
                    .message("Conversion successful")
                    .build();
                    
        } catch (IllegalArgumentException e) {
            return ConvertResponse.builder()
                    .success(false)
                    .format(format.toLowerCase())
                    .message("Conversion failed: " + e.getMessage())
                    .build();
        }
    }
    
    // TODO: AI Integration Point
    // Future method for AI-powered parsing
    /**
     * Convert HTML using AI-based parsing (Future implementation)
     * 
     * public ConvertResponse convertWithAI(String html, String instruction) {
     *     // 1. Call aiService.parse(html, instruction)
     *     // 2. Process AI response
     *     // 3. Return structured result
     *     
     *     AIParseResult aiResult = aiService.parse(html, instruction);
     *     return ConvertResponse.builder()
     *             .success(true)
     *             .format("json")
     *             .data(aiResult.getParsedData())
     *             .message("AI parsing successful")
     *             .build();
     * }
     */
}