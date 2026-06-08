package com.healthprediction.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AIService {

    @Value("${groq.api.key}")
    private String apiKey;

    public String predictRisk(double glucose,
                              double haemoglobin,
                              double cholesterol) {

        try {

            String prompt = """
                Patient Values:

                Glucose = %s
                Haemoglobin = %s
                Cholesterol = %s

                Return ONLY ONE LINE.

                Format:

                Low Risk - Healthy blood test values.

                OR

                Medium Risk - Slightly elevated cholesterol.

                OR

                High Risk - High glucose and cholesterol levels.
                """
                    .formatted(glucose, haemoglobin, cholesterol);

            RestTemplate restTemplate = new RestTemplate();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);

            Map<String, Object> body = Map.of(
                    "model", "llama-3.3-70b-versatile",
                    "messages", List.of(
                            Map.of(
                                    "role", "user",
                                    "content", prompt)));

            HttpEntity<Map<String, Object>> request =
                    new HttpEntity<>(body, headers);

            ResponseEntity<Map> response =
                    restTemplate.exchange(
                            "https://api.groq.com/openai/v1/chat/completions",
                            HttpMethod.POST,
                            request,
                            Map.class);

            List choices =
                    (List) response.getBody().get("choices");

            Map choice = (Map) choices.get(0);

            Map message =
                    (Map) choice.get("message");

            return message.get("content").toString().trim();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }
}