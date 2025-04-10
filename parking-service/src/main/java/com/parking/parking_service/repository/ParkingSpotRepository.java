package com.parking.parking_service.repository;

import com.parking.parking_service.model.entities.ParkingSpot;
import com.parking.parking_service.model.enums.SpotStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParkingSpotRepository extends JpaRepository<ParkingSpot, Long> {
    Optional<ParkingSpot> findBySpotNumberAndStatus(int spotNumber,SpotStatus status);
}
