package com.parking.vehicles_service.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;


@Entity
@Data
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String licensePlate;
    private String brand;

    @Column(updatable = false) // no es actualizable
    @JsonProperty(access = JsonProperty.Access.READ_ONLY) // Solo lectura en JSON
    private LocalDateTime entryTime;

    private LocalDateTime exitTime;

    @PrePersist // que al guardar se guarde el tiempo actual
    protected void onCreate() {
        this.entryTime = LocalDateTime.now();
    }

    // marcamos la salida del vehiculo
    protected void markExit() {
        this.exitTime = LocalDateTime.now();
    }
}
