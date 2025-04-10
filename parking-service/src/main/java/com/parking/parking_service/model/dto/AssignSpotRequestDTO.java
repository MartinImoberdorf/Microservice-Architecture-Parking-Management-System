package com.parking.parking_service.model.dto;


import com.parking.parking_service.model.enums.SpotStatus;
import lombok.Getter;

@Getter
public class AssignSpotRequestDTO {
    private String vehiclePlate;
    private int spotNumber;
}
