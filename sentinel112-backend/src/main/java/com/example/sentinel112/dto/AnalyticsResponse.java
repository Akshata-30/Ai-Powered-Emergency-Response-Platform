package com.example.sentinel112.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AnalyticsResponse {
    private String label;
    private Long count;
}