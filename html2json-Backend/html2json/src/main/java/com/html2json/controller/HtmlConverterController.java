package com.html2json.controller;

import com.html2json.model.dto.AIParseRequest;
import com.html2json.model.dto.ConvertRequest;
import com.html2json.model.dto.ConvertResponse;
import com.html2json.model.dto.ErrorResponse;
import com.html2json.service.ConverterService;
import com.html2json.service.AIService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * REST Controller for HTML conversion APIs
 * Provides endpoints for rule-based parsing and future AI integration
 */
@Slf4j
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class HtmlConverterController {
    
    private final ConverterService converterService;
    private final AIService aiService;
    
    // TODO: AI Integration Point
    // Future: Inject AIService for /api/ai-parse endpoint
    // private final AIService aiService;
    
    /**
     * Convert HTML to specified format using rule-based parsing
     * POST /api/convert
     * 
     * @param request ConvertRequest with html and format
     * @return ConvertResponse with converted data
     */
    @PostMapping("/convert")
    public ResponseEntity<ConvertResponse> convert(@Valid @RequestBody ConvertRequest request) {
        log.info("Converting HTML to format: {}", request.getFormat());
        
        try {
            ConvertResponse response = converterService.convert(
                request.getHtml(), 
                request.getFormat()
            );
            
            if (response.isSuccess()) {
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.badRequest().body(response);
            }
            
        } catch (Exception e) {
            log.error("Error converting HTML", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ConvertResponse.builder()
                            .success(false)
                            .format(request.getFormat())
                            .message("Internal server error: " + e.getMessage())
                            .build());
        }
    }
    
    /**
     * AI-powered HTML parsing endpoint (Future implementation)
     * POST /api/ai-parse
     * 
     * @param request AIParseRequest with html and instruction
     * @return Placeholder response for now
     */
   @PostMapping("/ai-parse")
public ResponseEntity<ConvertResponse> aiParse(@Valid @RequestBody AIParseRequest request) {
    log.info("AI parse request received from user instruction: {}", request.getInstruction());

    try {
        String aiResult = aiService.parse(request.getHtml(), request.getInstruction());

        return ResponseEntity.ok(
            ConvertResponse.builder()
                .success(true)
                .format("json")
                .message("AI parsing successful")
                .data(Map.of(
                    "instruction", request.getInstruction(),
                    "result", aiResult
                ))
                .build()
        );

    } catch (Exception e) {
        log.error("AI parsing failed", e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ConvertResponse.builder()
                        .success(false)
                        .format("json")
                        .message("AI parsing error: " + e.getMessage())
                        .build());
    }
}

    
    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        return ResponseEntity.ok(Map.of(
            "status", "UP",
            "service", "HTML2JSON Backend",
            "features", Map.of(
                "ruleBased", true,
                "aiParsing", false
            )
        ));
    }
    
    /**
     * Global exception handler for validation errors
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        
        return ResponseEntity.badRequest()
                .body(ErrorResponse.of(
                    "Validation failed",
                    errors.toString()
                ));
    }
    
    /**
     * Global exception handler for all other exceptions
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<ErrorResponse> handleAllExceptions(Exception ex) {
        log.error("Unhandled exception", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ErrorResponse.of(
                    "Internal server error",
                    ex.getMessage()
                ));
    }
}