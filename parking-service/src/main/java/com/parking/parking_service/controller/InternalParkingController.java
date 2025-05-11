package com.parking.parking_service.controller;

import com.parking.parking_service.model.dto.SpotRequestDTO;
import com.parking.parking_service.model.entities.ParkingSpot;
import com.parking.parking_service.service.ParkingServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/parkingSpots")
public class InternalParkingController {


    @Autowired
    private ParkingServiceImpl parkingServiceImpl;

    // desocupar parking
    @PutMapping("/release")
    public ResponseEntity<ParkingSpot> releaseSpot(@RequestBody SpotRequestDTO spotRequestDTO) {
        ParkingSpot assigned = parkingServiceImpl.releaseSpot(spotRequestDTO);
        return ResponseEntity.ok(assigned);
    }
    @GetMapping("/spot-number/{plate}")
    public ResponseEntity<Integer> getSpotNumberByVehiclePlate(@PathVariable("plate") String plate) {
        Integer spotNumber = parkingServiceImpl.getSpotNumberByVehiclePlate(plate);
        return ResponseEntity.ok(spotNumber);
    }
}
