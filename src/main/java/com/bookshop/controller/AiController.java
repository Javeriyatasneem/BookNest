package com.bookshop.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "*")
public class AiController {

    private static final String GROQ_API_KEY = "YOUR GROQ API";

    @PostMapping("/recommend")
    public ResponseEntity<String> recommend(@RequestBody Map<String, String> request) {
        String prompt = request.get("prompt")
            .replace("\\", "\\\\")
            .replace("\"", "'")
            .replace("\n", " ")
            .replace("\r", " ")
            .replace("\t", " ");

        String body = "{\"model\":\"llama-3.3-70b-versatile\",\"messages\":[{\"role\":\"user\",\"content\":\"" + prompt + "\"}],\"max_tokens\":500}";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(GROQ_API_KEY);

        HttpEntity<String> entity = new HttpEntity<>(body, headers);
        RestTemplate restTemplate = new RestTemplate();

        ResponseEntity<String> response = restTemplate.exchange(
            "https://api.groq.com/openai/v1/chat/completions",
            HttpMethod.POST, entity, String.class
        );

        return response;
    }
}