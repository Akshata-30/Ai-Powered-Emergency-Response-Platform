package com.example.sentinel112.service;

import com.example.sentinel112.dto.AiCallAnalysisResponse;
import com.example.sentinel112.enums.IncidentType;
import com.example.sentinel112.enums.Priority;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.util.List;

@Service
public class GeminiAiService {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${gemini.api.key}")
    private String geminiApiKey;

    @Value("${gemini.model}")
    private String geminiModel;

    public AiCallAnalysisResponse analyzeCall(String transcript) {
        System.out.println("GEMINI SERVICE CALLED");

        try {
            RestClient restClient = RestClient.create();

            String prompt = """
                    You are an emergency response AI assistant for Indian police 100/112 call data.

                    Analyze the emergency call transcript and return ONLY valid JSON.
                    Do not include markdown, explanation, or extra text.

                    Allowed incidentType values:
                    THEFT, ACCIDENT, FIRE, MEDICAL, WOMEN_SAFETY, CYBER_CRIME,
                    DOMESTIC_VIOLENCE, MISSING_PERSON, TRAFFIC_VIOLATION, ASSAULT, OTHER

                    Allowed priority values:
                    LOW, MEDIUM, HIGH, CRITICAL

                    JSON format:
                    {
                      "incidentType": "WOMEN_SAFETY",
                      "priority": "CRITICAL",
                      "summary": "Short summary",
                      "riskFlags": ["risk 1", "risk 2"],
                      "sopActions": ["action 1", "action 2", "action 3"]
                    }

                    Transcript:
                    %s
                    """.formatted(transcript);

            String requestBody = """
                    {
                      "contents": [
                        {
                          "parts": [
                            {
                              "text": %s
                            }
                          ]
                        }
                      ]
                    }
                    """.formatted(objectMapper.writeValueAsString(prompt));

            String url = "https://generativelanguage.googleapis.com/v1beta/models/"
                    + geminiModel
                    + ":generateContent?key="
                    + geminiApiKey;

            String response = restClient.post()
                    .uri(url)
                    .header("Content-Type", "application/json")
                    .body(requestBody)
                    .retrieve()
                    .body(String.class);

            JsonNode root = objectMapper.readTree(response);

            String aiText = root.path("candidates")
                    .get(0)
                    .path("content")
                    .path("parts")
                    .get(0)
                    .path("text")
                    .asText();

            aiText = aiText
                    .replace("```json", "")
                    .replace("```", "")
                    .trim();

            JsonNode aiJson = objectMapper.readTree(aiText);

            return AiCallAnalysisResponse.builder()
                    .incidentType(IncidentType.valueOf(aiJson.path("incidentType").asText("OTHER")))
                    .priority(Priority.valueOf(aiJson.path("priority").asText("MEDIUM")))
                    .summary(aiJson.path("summary").asText())
                    .riskFlags(objectMapper.convertValue(
                            aiJson.path("riskFlags"),
                            objectMapper.getTypeFactory().constructCollectionType(List.class, String.class)
                    ))
                    .sopActions(objectMapper.convertValue(
                            aiJson.path("sopActions"),
                            objectMapper.getTypeFactory().constructCollectionType(List.class, String.class)
                    ))
                    .build();

        } catch (RestClientResponseException e) {
            String errorMessage = "Gemini API Error: "
                    + e.getStatusCode()
                    + " - "
                    + e.getResponseBodyAsString();

            System.out.println(errorMessage);

            return AiCallAnalysisResponse.builder()
                    .incidentType(IncidentType.OTHER)
                    .priority(Priority.MEDIUM)
                    .summary(errorMessage)
                    .riskFlags(List.of("AI_PROCESSING_ERROR"))
                    .sopActions(List.of(
                            "Check Gemini API key",
                            "Check Gemini model name",
                            "Check Gemini quota or billing"
                    ))
                    .build();

        } catch (Exception e) {
            String errorMessage = "Java Error: "
                    + e.getClass().getSimpleName()
                    + " - "
                    + e.getMessage();

            e.printStackTrace();

            return AiCallAnalysisResponse.builder()
                    .incidentType(IncidentType.OTHER)
                    .priority(Priority.MEDIUM)
                    .summary(errorMessage)
                    .riskFlags(List.of("AI_PROCESSING_ERROR"))
                    .sopActions(List.of(
                            "Check Gemini response parsing",
                            "Check backend console"
                    ))
                    .build();
        }
    }
}