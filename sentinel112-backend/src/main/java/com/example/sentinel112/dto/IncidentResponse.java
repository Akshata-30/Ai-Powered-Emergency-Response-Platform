package com.example.sentinel112.dto;

import com.example.sentinel112.enums.IncidentStatus;
import com.example.sentinel112.enums.IncidentType;
import com.example.sentinel112.enums.Priority;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class IncidentResponse {
    private Long id;
    private String callerName;
    private String phoneNumber;
    private IncidentType incidentType;
    private String description;
    private String location;
    private Double latitude;
    private Double longitude;
    private String policeStation;
    private Priority priority;
    private IncidentStatus status;
    private LocalDateTime reportedAt;
    private LocalDateTime closedAt;
}
