package com.parking.parking_service.controller;

import com.parking.parking_service.model.dto.AssignSpotRequestDTO;
import com.parking.parking_service.model.dto.CreateParkingSpotDTO;
import com.parking.parking_service.model.entities.ParkingSpot;
import com.parking.parking_service.service.ParkingServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parkingSpots")
public class ParkingSpotsController {

    @Autowired
    private ParkingServiceImpl parkingServiceImpl;


    // add nuevo parking disponible
    @PostMapping
    public ResponseEntity<?> addParking(@RequestBody CreateParkingSpotDTO createParkingSpotDTO){
        try{
            ParkingSpot created = parkingServiceImpl.addParkingSpot(createParkingSpotDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        }catch (Exception e){
            return ResponseEntity.internalServerError().build();
        }
    }

    // ocupar parking
    @PostMapping("/assign")
    public ResponseEntity<ParkingSpot> assignSpot(@RequestBody AssignSpotRequestDTO assignSpotRequestDTO) {
        ParkingSpot assigned = parkingServiceImpl.assignSpot(assignSpotRequestDTO);
        return ResponseEntity.ok(assigned);
    }

    // obtener todos los parking spots
    @GetMapping
    public ResponseEntity<List<ParkingSpot>> getAllParkingSpot(){
        List<ParkingSpot> parkingSpots = parkingServiceImpl.getAllParkingSpot();
        return ResponseEntity.ok(parkingSpots);
    }
}
