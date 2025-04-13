package com.parking.parking_service.model.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.parking.parking_service.model.enums.SpotStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class ParkingSpot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(unique = true)
    private int spotNumber;
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Enumerated(EnumType.STRING)
    private SpotStatus status; // AVAILABLE, OCCUPIED

    private String vehiclePlate;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY) // Solo lectura en JSON
    private LocalDateTime entryTime;

}
