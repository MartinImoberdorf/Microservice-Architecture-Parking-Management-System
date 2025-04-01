package com.parking.vehicles_service.service;

import com.parking.vehicles_service.model.Vehicule;
import com.parking.vehicles_service.repository.VehiculeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.webjars.NotFoundException;

import java.util.List;

@Service
public class VehiculesServiceImpl implements VehiculesService {

    @Autowired
    private VehiculeRepository vehiculeRepository;

    @Override
    public void addVehicule(Vehicule vehicule) {
        // manejamos que no sean null
        if (vehicule.getLicensePlate() == null || vehicule.getBrand() == null) {
            throw new IllegalArgumentException("Vehicule data is incomplete");
        }
        vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> getAllVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public List<Vehicule> findVehiculeByLicensePlate(String licensePlate) {
        try{
            return vehiculeRepository.findVehiculeByLicensePlate(licensePlate);
        } catch (Exception e) {
            throw new NotFoundException("Vehicule not found with license plate: " + licensePlate);
        }

    }
}
