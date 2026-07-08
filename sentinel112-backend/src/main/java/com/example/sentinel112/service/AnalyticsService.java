package com.example.sentinel112.service;

import com.example.sentinel112.dto.AnalyticsResponse;
import com.example.sentinel112.repository.IncidentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.sentinel112.dto.HotspotResponse;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final IncidentRepository incidentRepository;

    public List<AnalyticsResponse> getCountByIncidentType() {
        return incidentRepository.countByIncidentType();
    }

    public List<AnalyticsResponse> getCountByStatus() {
        return incidentRepository.countByStatus();
    }

    public List<AnalyticsResponse> getCountByPriority() {
        return incidentRepository.countByPriority();
    }

    public List<AnalyticsResponse> getCountByPoliceStation() {
        return incidentRepository.countByPoliceStation();
    }
    public List<HotspotResponse> getHotspots() {
        return incidentRepository.findHotspots();
    }
}