package com.parking.vehicles_service.service;

import com.parking.vehicles_service.model.Vehicle;

import java.util.List;

public interface VehiclesService {
    public void addVehicle(Vehicle vehicle);
    public List<Vehicle> getAllVehicles();
    public List<Vehicle> findVehicleByLicensePlate(String licensePlate);
}
