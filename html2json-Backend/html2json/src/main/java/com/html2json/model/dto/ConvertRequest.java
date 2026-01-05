package com.html2json.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request DTO for /api/convert endpoint
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConvertRequest {
    
    @NotBlank(message = "HTML content is required")
    private String html;
    
    @NotBlank(message = "Format is required")
    @Pattern(regexp = "json|text|markdown", flags = Pattern.Flag.CASE_INSENSITIVE, 
             message = "Format must be one of: json, text, markdown")
    private String format;
}