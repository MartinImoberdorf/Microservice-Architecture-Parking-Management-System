package com.parking.parking_service.service;


import com.parking.parking_service.model.dto.AssignSpotRequestDTO;
import com.parking.parking_service.model.dto.CreateParkingSpotDTO;
import com.parking.parking_service.model.entities.ParkingSpot;

import java.util.List;

public interface ParkingSpotService {
    public  ParkingSpot addParkingSpot(CreateParkingSpotDTO createParkingSpotDTO);
    public ParkingSpot assignSpot(AssignSpotRequestDTO assignSpotRequestDTO);
    public List<ParkingSpot> getAllParkingSpot();
}
