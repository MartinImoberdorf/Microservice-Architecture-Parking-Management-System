package com.parking.vehicles_service.model;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;


@Entity
@Data
public class Vehicule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String licensePlate;
    private String brand;

    @Column(updatable = false) // no es actualizable
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    @PrePersist // que al guardar se guarde el tiempo actual
    protected void onCreate() {
        this.entryTime = LocalDateTime.now();
    }
}
