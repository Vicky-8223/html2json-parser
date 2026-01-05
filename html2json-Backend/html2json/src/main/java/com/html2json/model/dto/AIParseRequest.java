package com.html2json.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request DTO for /api/ai-parse endpoint (future AI integration)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AIParseRequest {
    
    @NotBlank(message = "HTML content is required")
    private String html;
    
    @NotBlank(message = "Instruction is required")
    private String instruction;
}