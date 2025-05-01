package com.parking.parking_service.repository;

import com.parking.parking_service.model.dto.SpotRequestDTO;
import com.parking.parking_service.model.entities.ParkingSpot;
import com.parking.parking_service.model.enums.SpotStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParkingSpotRepository extends JpaRepository<ParkingSpot, Long> {
    Optional<ParkingSpot> findBySpotNumberAndStatus(int spotNumber,SpotStatus status);

    @Query("SELECT p FROM ParkingSpot p WHERE p.spotNumber = :spotNumber AND p.status = :status AND p.vehiclePlate = :vehiclePlate")
    Optional<ParkingSpot> findBySpotNumberAndStatusAndPlate(@Param("spotNumber") int spotNumber, @Param("status") SpotStatus status, @Param("vehiclePlate") String vehiclePlate);

    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN TRUE ELSE FALSE END FROM ParkingSpot p WHERE p.vehiclePlate = :vehiclePlate AND p.status = 'OCCUPIED'")
    Boolean existsByVehiclePlate(@Param("vehiclePlate") String vehiclePlate);


    @Query("SELECT p.spotNumber FROM ParkingSpot p WHERE p.vehiclePlate = :plate AND p.status = 'OCCUPIED'")
    Optional<Integer> findSpotNumberByVehiclePlate(@Param("plate") String plate);

    boolean existsBySpotNumber(int spotNumber);

}

