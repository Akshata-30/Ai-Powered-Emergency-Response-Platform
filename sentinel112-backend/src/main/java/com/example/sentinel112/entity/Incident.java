package com.example.sentinel112.entity;

import com.example.sentinel112.enums.IncidentStatus;
import com.example.sentinel112.enums.IncidentType;
import com.example.sentinel112.enums.Priority;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "incidents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String callerName;
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    private IncidentType incidentType;

    @Column(length = 1000)
    private String description;

    private String location;

    private Double latitude;
    private Double longitude;
    private String policeStation;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    private IncidentStatus status;
    private LocalDateTime reportedAt;
    private LocalDateTime closedAt;
}
