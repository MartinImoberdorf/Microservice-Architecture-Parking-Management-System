package com.parking.vehicles_service.service;

import com.parking.vehicles_service.model.Vehicule;
import com.parking.vehicles_service.repository.VehiculeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VehiculesServiceImpl implements VehiculesService {

    @Autowired
    private VehiculeRepository vehiculeRepository;

    @Override
    public void addVehicule(Vehicule vehicule) {
        vehiculeRepository.save(vehicule);
    }
}
