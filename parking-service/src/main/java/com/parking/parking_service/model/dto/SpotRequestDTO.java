package com.parking.parking_service.model.dto;


import lombok.Getter;

@Getter
public class SpotRequestDTO {
    private String vehiclePlate;
    private int spotNumber;
}
