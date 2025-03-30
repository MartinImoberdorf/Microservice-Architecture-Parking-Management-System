package com.parking.vehicles_service.controller;

import com.parking.vehicles_service.model.Vehicule;
import com.parking.vehicles_service.service.VehiculesServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Swagger -> http://localhost:8090/api/v1/swagger-ui.html

@RestController
@RequestMapping("/vehicules")
public class VehiculesController {

    @Autowired
    private VehiculesServiceImpl vehiculesServiceImpl;

    @PostMapping
    public ResponseEntity<?> addVehicule(@RequestBody Vehicule vehicule){
        try {
            vehiculesServiceImpl.addVehicule(vehicule);
            return ResponseEntity.ok(vehicule);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Something is wrong");
        }
    }

    @GetMapping
    public ResponseEntity<List<Vehicule>> getAllVehicules(){
        List<Vehicule> vehicules = vehiculesServiceImpl.getAllVehicules();
        if (vehicules.isEmpty()) { // si no hay vehiculos registrados
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(vehicules);
    }

    @GetMapping(path = "{licensePlate}")
    public ResponseEntity<List<Vehicule>>  findVehiculeByLicensePlate(@PathVariable("licensePlate") String licensePlate){
        try {
            List<Vehicule> vehicules = vehiculesServiceImpl.findVehiculeByLicensePlate(licensePlate);
            if (vehicules.isEmpty()) {// Si no encuentra nada, si no hay vehiculos devuelve un 404
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(vehicules); // si encuentra algo devuelve los vehiculos y un 202
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build(); // Error 500
        }
    }
}
