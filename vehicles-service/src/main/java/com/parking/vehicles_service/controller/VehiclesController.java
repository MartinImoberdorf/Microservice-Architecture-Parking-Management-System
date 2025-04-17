package com.parking.vehicles_service.controller;

import com.parking.vehicles_service.model.entity.Vehicle;
import com.parking.vehicles_service.service.VehiclesServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Swagger -> http://localhost:8090/api/v1/swagger-ui.html

@RestController
@RequestMapping("/vehicles")
public class VehiclesController {

    @Autowired
    private VehiclesServiceImpl vehiclesServiceImpl;

    @PostMapping
    public ResponseEntity<?> addVehicle(@RequestBody Vehicle vehicle){
        try {
            vehiclesServiceImpl.addVehicle(vehicle);
            return ResponseEntity.ok(vehicle);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Something is wrong");
        }
    }

    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles(){
        List<Vehicle> vehicles = vehiclesServiceImpl.getAllVehicles();
        if (vehicles.isEmpty()) { // si no hay vehiculos registrados
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(vehicles);
    }

    @GetMapping("{licensePlate}")
    public ResponseEntity<List<Vehicle>>  findVehicleByLicensePlate(@PathVariable("licensePlate") String licensePlate){
        try {
            List<Vehicle> vehicles = vehiclesServiceImpl.findVehicleByLicensePlate(licensePlate);
            if (vehicles.isEmpty()) {// Si no encuentra nada, si no hay vehiculos devuelve un 404
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(vehicles); // si encuentra algo devuelve los vehiculos y un 202
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build(); // Error 500
        }
    }

    // verifica si la patente fue registrada y no salio
    @GetMapping("/activeToday/{licensePlate}")
    public ResponseEntity<Boolean> isVehicleActiveToday(@PathVariable String licensePlate) {
        boolean exists = vehiclesServiceImpl.wasRegisteredToday(licensePlate);
        return ResponseEntity.ok(exists);
    }


    // desocupar parking
    @PutMapping("/release/{licensePlate}")
    public ResponseEntity<Vehicle> releaseSpot(@PathVariable("licensePlate") String plate) {
        Vehicle vehicle = vehiclesServiceImpl.releaseVehicle(plate);
        return ResponseEntity.ok(vehicle);
    }
}
