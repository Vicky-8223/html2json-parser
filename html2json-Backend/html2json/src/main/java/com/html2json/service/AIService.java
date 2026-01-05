package com.html2json.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class AIService {

    private final RestTemplate restTemplate = new RestTemplate();

    public String parse(String html, String instruction) {
        String url = "http://localhost:5000/api/ai-parse"; // Python AI service

        Map<String, String> request = new HashMap<>();
        request.put("html", html);
        request.put("instruction", instruction);

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
            Map<String, Object> body = response.getBody();

            if (body != null && body.containsKey("result")) {
                return body.get("result").toString();
            } else {
                return "No valid response from AI service.";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Error connecting to AI service: " + e.getMessage();
        }
    }
}
