package com.example.sentinel112.dto;

import com.example.sentinel112.enums.IncidentType;
import com.example.sentinel112.enums.Priority;
import lombok.*;

import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AiCallAnalysisResponse {

    private IncidentType incidentType;
    private Priority priority;
    private String summary;
    private List<String> riskFlags;
    private List<String> sopActions;
}
