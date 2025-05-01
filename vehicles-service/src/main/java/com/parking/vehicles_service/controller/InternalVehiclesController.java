package com.parking.vehicles_service.controller;

import com.parking.vehicles_service.service.VehiclesServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/vehicles")
public class InternalVehiclesController {

    @Autowired
    private VehiclesServiceImpl vehiclesServiceImpl;

    // verifica si la patente fue registrada y no salio
    @GetMapping("/activeToday/{licensePlate}")
    public ResponseEntity<Boolean> isVehicleActiveToday(@PathVariable String licensePlate) {
        boolean exists = vehiclesServiceImpl.wasRegisteredToday(licensePlate);
        return ResponseEntity.ok(exists);
    }


}
