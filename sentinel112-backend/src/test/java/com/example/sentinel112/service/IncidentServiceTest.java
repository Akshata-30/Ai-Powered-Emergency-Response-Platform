package com.example.sentinel112.service;

import com.example.sentinel112.dto.IncidentRequest;
import com.example.sentinel112.dto.IncidentResponse;
import com.example.sentinel112.entity.Incident;
import com.example.sentinel112.enums.IncidentStatus;
import com.example.sentinel112.enums.IncidentType;
import com.example.sentinel112.enums.Priority;
import com.example.sentinel112.repository.IncidentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class IncidentServiceTest {

    @Mock
    private IncidentRepository incidentRepository;

    @InjectMocks
    private IncidentService incidentService;

    @Test
    void createIncident_ShouldSaveIncidentWithOpenStatus() {
        IncidentRequest request = new IncidentRequest();
        request.setCallerName("Rahul Naik");
        request.setPhoneNumber("9876543210");
        request.setIncidentType(IncidentType.THEFT);
        request.setDescription("Bike theft reported near Panaji Market");
        request.setLocation("Panaji Market, Goa");
        request.setLatitude(15.4909);
        request.setLongitude(73.8278);
        request.setPoliceStation("Panaji Police Station");
        request.setPriority(Priority.HIGH);

        Incident savedIncident = Incident.builder()
                .id(1L)
                .callerName("Rahul Naik")
                .phoneNumber("9876543210")
                .incidentType(IncidentType.THEFT)
                .description("Bike theft reported near Panaji Market")
                .location("Panaji Market, Goa")
                .latitude(15.4909)
                .longitude(73.8278)
                .policeStation("Panaji Police Station")
                .priority(Priority.HIGH)
                .status(IncidentStatus.OPEN)
                .build();

        when(incidentRepository.save(any(Incident.class))).thenReturn(savedIncident);

        IncidentResponse response = incidentService.createIncident(request);

        assertEquals(1L, response.getId());
        assertEquals("Rahul Naik", response.getCallerName());
        assertEquals(IncidentType.THEFT, response.getIncidentType());
        assertEquals(Priority.HIGH, response.getPriority());
        assertEquals(IncidentStatus.OPEN, response.getStatus());

        verify(incidentRepository).save(any(Incident.class));
    }

    @Test
    void getIncidentById_ShouldReturnIncident_WhenIncidentExists() {
        Incident incident = Incident.builder()
                .id(1L)
                .callerName("Rahul Naik")
                .incidentType(IncidentType.THEFT)
                .priority(Priority.HIGH)
                .status(IncidentStatus.OPEN)
                .build();

        when(incidentRepository.findById(1L)).thenReturn(Optional.of(incident));

        IncidentResponse response = incidentService.getIncidentById(1L);

        assertEquals(1L, response.getId());
        assertEquals("Rahul Naik", response.getCallerName());
        assertEquals(IncidentType.THEFT, response.getIncidentType());
    }

    @Test
    void getIncidentById_ShouldThrowException_WhenIncidentNotFound() {
        when(incidentRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> incidentService.getIncidentById(99L)
        );

        assertEquals("Incident not found with id:99", exception.getMessage());
    }

    @Test
    void updateIncidentStatus_ShouldUpdateStatusAndClosedAt() {
        Incident incident = Incident.builder()
                .id(1L)
                .callerName("Rahul Naik")
                .incidentType(IncidentType.THEFT)
                .priority(Priority.HIGH)
                .status(IncidentStatus.OPEN)
                .build();

        Incident updatedIncident = Incident.builder()
                .id(1L)
                .callerName("Rahul Naik")
                .incidentType(IncidentType.THEFT)
                .priority(Priority.HIGH)
                .status(IncidentStatus.RESOLVED)
                .build();

        when(incidentRepository.findById(1L)).thenReturn(Optional.of(incident));
        when(incidentRepository.save(any(Incident.class))).thenReturn(updatedIncident);

        IncidentResponse response = incidentService.updateIncidentStatus(1L, IncidentStatus.RESOLVED);

        assertEquals(IncidentStatus.RESOLVED, response.getStatus());

        verify(incidentRepository).save(any(Incident.class));
    }
}