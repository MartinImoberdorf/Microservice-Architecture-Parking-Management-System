package com.parking.vehicles_service.service;

import com.parking.vehicles_service.model.Vehicule;

import java.util.List;

public interface VehiculesService {
    public void addVehicule(Vehicule vehicule);
    public List<Vehicule> getAllVehicules();
}
