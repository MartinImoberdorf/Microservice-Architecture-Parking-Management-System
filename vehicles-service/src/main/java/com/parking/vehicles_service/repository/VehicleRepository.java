package com.parking.vehicles_service.repository;

import com.parking.vehicles_service.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    @Query("SELECT v FROM Vehicle v WHERE v.licensePlate=?1")
    List<Vehicle> findVehicleByLicensePlate(String licensePlate);
}
