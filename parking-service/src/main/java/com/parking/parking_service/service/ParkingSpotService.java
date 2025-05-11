package com.parking.parking_service.service;


import com.parking.parking_service.model.dto.SpotRequestDTO;
import com.parking.parking_service.model.dto.CreateParkingSpotDTO;
import com.parking.parking_service.model.entities.ParkingSpot;

import java.util.List;

public interface ParkingSpotService {
    public  ParkingSpot addParkingSpot(CreateParkingSpotDTO createParkingSpotDTO);
    public ParkingSpot assignSpot(SpotRequestDTO spotRequestDTO);
    public List<ParkingSpot> getAllParkingSpot();
    public  ParkingSpot releaseSpot(SpotRequestDTO spotRequestDTO);
    public Integer getSpotNumberByVehiclePlate(String vehiclePlate);
}
