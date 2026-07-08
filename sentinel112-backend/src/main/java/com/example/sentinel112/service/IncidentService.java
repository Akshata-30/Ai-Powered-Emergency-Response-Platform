package com.example.sentinel112.service;


import com.example.sentinel112.dto.IncidentRequest;
import com.example.sentinel112.dto.IncidentResponse;
import com.example.sentinel112.entity.Incident;
import com.example.sentinel112.enums.IncidentStatus;
import com.example.sentinel112.enums.IncidentType;
import com.example.sentinel112.enums.Priority;
import com.example.sentinel112.repository.IncidentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IncidentService {

    private final IncidentRepository incidentRepository;

    public IncidentResponse createIncident(IncidentRequest request){
        Incident incident = Incident.builder()
                .callerName(request.getCallerName())
                .phoneNumber(request.getPhoneNumber())
                .incidentType(request.getIncidentType())
                .description(request.getDescription())
                .location(request.getLocation())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .policeStation(request.getPoliceStation())
                .priority(request.getPriority())
                .status(IncidentStatus.OPEN)
                .reportedAt(LocalDateTime.now())
                .build();

        Incident savedIncident = incidentRepository.save(incident);
        return mapToResponse(savedIncident);
    }

    public List<IncidentResponse>getAllIncidents(){
        return incidentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public IncidentResponse getIncidentById(Long id){
        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Incident not found with id:" + id));

        return mapToResponse(incident);
    }

    public IncidentResponse updateIncidentStatus(Long id, IncidentStatus status){
        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Incident not found with id:" + id));

        incident.setStatus(status);

        if(status == IncidentStatus.CLOSED || status == IncidentStatus.RESOLVED){
            incident.setClosedAt(LocalDateTime.now());
        }

        Incident updatedIncident = incidentRepository.save(incident);
        return mapToResponse(updatedIncident);
    }
    public List<IncidentResponse> getIncidentsByType(IncidentType incidentType) {
        return incidentRepository.findByIncidentType(incidentType)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<IncidentResponse> getIncidentsByStatus(IncidentStatus status) {
        return incidentRepository.findByStatus(status)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<IncidentResponse> getIncidentsByPriority(Priority priority) {
        return incidentRepository.findByPriority(priority)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<IncidentResponse> getIncidentsByPoliceStation(String policeStation) {
        return incidentRepository.findByPoliceStationIgnoreCase(policeStation)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private IncidentResponse mapToResponse(Incident incident){
        return IncidentResponse.builder()
                .id(incident.getId())
                .callerName(incident.getCallerName())
                .phoneNumber(incident.getPhoneNumber())
                .incidentType(incident.getIncidentType())
                .description(incident.getDescription())
                .location(incident.getLocation())
                .latitude(incident.getLatitude())
                .longitude(incident.getLongitude())
                .policeStation(incident.getPoliceStation())
                .priority(incident.getPriority())
                .status(incident.getStatus())
                .reportedAt(incident.getReportedAt())
                .closedAt(incident.getClosedAt())
                .build();
    }


}
