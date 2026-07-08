package com.example.sentinel112.repository;

import com.example.sentinel112.dto.HotspotResponse;
import com.example.sentinel112.entity.Incident;
import com.example.sentinel112.enums.IncidentStatus;
import com.example.sentinel112.enums.IncidentType;
import com.example.sentinel112.enums.Priority;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.sentinel112.dto.AnalyticsResponse;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface IncidentRepository extends JpaRepository<Incident,Long> {
    List<Incident> findByIncidentType(IncidentType incidentType);
    List<Incident> findByStatus(IncidentStatus status);
    List<Incident> findByPriority(Priority priority);
    List<Incident> findByPoliceStationIgnoreCase(String PoliceStation);

    @Query("SELECT new com.example.sentinel112.dto.AnalyticsResponse(CAST(i.incidentType AS string), COUNT(i)) " +
            "FROM Incident i GROUP BY i.incidentType")
    List<AnalyticsResponse> countByIncidentType();

    @Query("SELECT new com.example.sentinel112.dto.AnalyticsResponse(CAST(i.status AS string), COUNT(i)) " +
            "FROM Incident i GROUP BY i.status")
    List<AnalyticsResponse> countByStatus();

    @Query("SELECT new com.example.sentinel112.dto.AnalyticsResponse(CAST(i.priority AS string), COUNT(i)) " +
            "FROM Incident i GROUP BY i.priority")
    List<AnalyticsResponse> countByPriority();

    @Query("SELECT new com.example.sentinel112.dto.AnalyticsResponse(i.policeStation, COUNT(i)) " +
            "FROM Incident i GROUP BY i.policeStation")
    List<AnalyticsResponse> countByPoliceStation();

    @Query("SELECT new com.example.sentinel112.dto.HotspotResponse(i.location, i.latitude, i.longitude, COUNT(i)) " +
            "FROM Incident i " +
            "WHERE i.latitude IS NOT NULL AND i.longitude IS NOT NULL " +
            "GROUP BY i.location, i.latitude, i.longitude " +
            "ORDER BY COUNT(i) DESC")
    List<HotspotResponse> findHotspots();
}
