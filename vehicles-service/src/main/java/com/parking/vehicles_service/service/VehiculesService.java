package com.parking.vehicles_service.service;

import com.parking.vehicles_service.model.Vehicule;

import java.util.List;
import java.util.Optional;

public interface VehiculesService {
    public void addVehicule(Vehicule vehicule);
    public List<Vehicule> getAllVehicules();
    public List<Vehicule> findVehiculeByLicensePlate(String licensePlate);
}
