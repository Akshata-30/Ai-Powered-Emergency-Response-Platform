package com.example.sentinel112.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AiCallAnalysisRequest {

    @NotBlank
    private String transcript;
}
