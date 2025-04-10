package com.parking.vehicles_service.service;

import com.parking.vehicles_service.model.entity.Vehicle;
import com.parking.vehicles_service.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.webjars.NotFoundException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class VehiclesServiceImpl implements VehiclesService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Override
    public void addVehicle(Vehicle vehicle) {
        // manejamos que no sean null
        if (vehicle.getLicensePlate() == null || vehicle.getBrand() == null) {
            throw new IllegalArgumentException("Vehicle data is incomplete");
        }
        vehicleRepository.save(vehicle);
    }

    @Override
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    @Override
    public List<Vehicle> findVehicleByLicensePlate(String licensePlate) {
        try{
            return vehicleRepository.findVehicleByLicensePlate(licensePlate);
        } catch (Exception e) {
            throw new NotFoundException("Vehicle not found with license plate: " + licensePlate);
        }

    }

    // saber si dado una licensePlate un auto fue registrado hoy
    @Override
    public boolean wasRegisteredToday(String licensePlate) {
        LocalDate today = LocalDate.now();
        LocalDateTime start = today.atStartOfDay();
        LocalDateTime end = today.atTime(LocalTime.MAX);

        return vehicleRepository.existsByLicensePlateRegisteredTodayAndNotExited(licensePlate, start, end);
    }
}
