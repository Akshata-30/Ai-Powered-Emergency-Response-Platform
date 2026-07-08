package com.example.sentinel112.dto;

import com.example.sentinel112.enums.IncidentType;
import com.example.sentinel112.enums.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IncidentRequest {

    @NotBlank
    private String callerName;

    @NotBlank
    private String phoneNumber;

    @NotNull
    private IncidentType incidentType;

    @NotBlank
    private String description;

    @NotBlank
    private String location;

    private Double latitude;

    private Double longitude;

    @NotBlank
    private String policeStation;

    @NotNull
    private Priority priority;
}
