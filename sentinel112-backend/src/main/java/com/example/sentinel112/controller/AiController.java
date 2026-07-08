package com.example.sentinel112.controller;

import com.example.sentinel112.dto.AiCallAnalysisRequest;
import com.example.sentinel112.dto.AiCallAnalysisResponse;
import com.example.sentinel112.service.GeminiAiService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AiController {

    private final GeminiAiService geminiAiService;
    @PostMapping("/analyze-call")
    @PreAuthorize("hasAnyRole('ADMIN','DISPATCHER','ANALYST')")
    public AiCallAnalysisResponse analyzeCall(@Valid @RequestBody AiCallAnalysisRequest request) {
        return geminiAiService.analyzeCall(request.getTranscript());
    }
}