package com.example.sentinel112.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class HotspotResponse {
    private String location;
    private Double latitude;
    private Double longitude;
    private Long incidentCount;
}
