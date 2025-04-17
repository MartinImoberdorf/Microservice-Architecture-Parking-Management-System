package com.parking.vehicles_service.model.dto;

import lombok.Data;

@Data
public class SpotRequestDTO {
    private String vehiclePlate;
    private int spotNumber;
}