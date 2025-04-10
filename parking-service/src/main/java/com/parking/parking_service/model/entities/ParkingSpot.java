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
    private int spotNumber;
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Enumerated(EnumType.STRING)
    private SpotStatus status; // AVAILABLE, OCCUPIED

    private String vehiclePlate;

    @Column(updatable = false) // no es actualizable
    @JsonProperty(access = JsonProperty.Access.READ_ONLY) // Solo lectura en JSON
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    // marcamos la salida del vehiculo
    protected void markExit() {
        this.exitTime = LocalDateTime.now();
    }
}
