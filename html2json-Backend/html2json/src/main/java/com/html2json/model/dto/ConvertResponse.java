package com.html2json.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Response DTO for /api/convert endpoint
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConvertResponse {
    
    private boolean success;
    private String format;
    private Object data; // Flexible to support JSON object, text string, or markdown string
    private String message;
}