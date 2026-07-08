package com.example.sentinel112.controller;

import com.example.sentinel112.dto.AnalyticsResponse;
import com.example.sentinel112.dto.HotspotResponse;
import com.example.sentinel112.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @GetMapping("/count-by-type")
    public List<AnalyticsResponse> getCountByIncidentType() {
        return analyticsService.getCountByIncidentType();
    }

    @GetMapping("/count-by-status")
    public List<AnalyticsResponse> getCountByStatus() {
        return analyticsService.getCountByStatus();
    }

    @GetMapping("/count-by-priority")
    public List<AnalyticsResponse> getCountByPriority() {
        return analyticsService.getCountByPriority();
    }

    @GetMapping("/station-workload")
    public List<AnalyticsResponse> getCountByPoliceStation() {
        return analyticsService.getCountByPoliceStation();
    }

    @GetMapping("/hotspots")
    public List<HotspotResponse> getHotspots() {
        return analyticsService.getHotspots();
    }
}