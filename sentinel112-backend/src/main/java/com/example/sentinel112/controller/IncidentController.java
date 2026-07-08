package com.example.sentinel112.controller;

import com.example.sentinel112.dto.IncidentRequest;
import com.example.sentinel112.dto.IncidentResponse;
import com.example.sentinel112.enums.IncidentStatus;
import com.example.sentinel112.enums.IncidentType;
import com.example.sentinel112.enums.Priority;
import com.example.sentinel112.service.IncidentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidents")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class IncidentController {

    private final IncidentService incidentService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','DISPATCHER')")
    public IncidentResponse createIncident(@Valid @RequestBody IncidentRequest request){
        return incidentService.createIncident(request);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','DISPATCHER','OFFICER')")
    public List<IncidentResponse>getAllIncidents(){
        return incidentService.getAllIncidents();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','DISPATCHER','OFFICER')")
    public IncidentResponse getIncidentById(@PathVariable Long id){
        return incidentService.getIncidentById(id);
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN','OFFICER')")
    public IncidentResponse updateIncidentStatus(@PathVariable Long id, @RequestParam IncidentStatus status){
        return incidentService.updateIncidentStatus(id,status);
    }

    @GetMapping("/type/{incidentType}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DISPATCHER', 'OFFICER')")
    public List<IncidentResponse> getIncidentsByType(@PathVariable IncidentType incidentType) {
        return incidentService.getIncidentsByType(incidentType);
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DISPATCHER', 'OFFICER')")
    public List<IncidentResponse> getIncidentsByStatus(@PathVariable IncidentStatus status) {
        return incidentService.getIncidentsByStatus(status);
    }

    @GetMapping("/priority/{priority}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DISPATCHER', 'OFFICER')")
    public List<IncidentResponse> getIncidentsByPriority(@PathVariable Priority priority) {
        return incidentService.getIncidentsByPriority(priority);
    }

    @GetMapping("/station/{policeStation}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DISPATCHER', 'OFFICER')")
    public List<IncidentResponse> getIncidentsByPoliceStation(@PathVariable String policeStation) {
        return incidentService.getIncidentsByPoliceStation(policeStation);
    }


}
