package com.parking.vehicles_service.repository;

import com.parking.vehicles_service.model.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {
    @Query("SELECT v FROM Vehicule v WHERE v.licensePlate=?1")
    List<Vehicule> findVehiculeByLicensePlate(String licensePlate);
}
