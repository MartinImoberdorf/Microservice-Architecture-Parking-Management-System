package com.parking.vehicles_service.model.entity;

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
    @JsonProperty(access = JsonProperty.Access.READ_ONLY) // Solo lectura en JSON
    private LocalDateTime entryTime;
    @JsonProperty(access = JsonProperty.Access.READ_ONLY) // Solo lectura en JSON
    private LocalDateTime exitTime;

}
