package com.parking.vehicles_service.controller;

import com.parking.vehicles_service.model.Vehicule;
import com.parking.vehicles_service.service.VehiculesServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;


@Controller
@RequestMapping(path = "/vehicules")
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
        return ResponseEntity.ok(vehicules);
    }
}
