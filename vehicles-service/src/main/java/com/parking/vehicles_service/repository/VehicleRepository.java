package com.parking.vehicles_service.repository;

import com.parking.vehicles_service.model.entity.Vehicle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    @Query("SELECT v FROM Vehicle v WHERE v.licensePlate=?1")
    List<Vehicle> findVehicleByLicensePlate(String licensePlate);

    @Query("SELECT COUNT(v) = 0 FROM Vehicle v WHERE v.licensePlate = :licensePlate AND v.entryTime BETWEEN :start AND :end AND v.exitTime IS NOT NULL")
    boolean existsByLicensePlateRegisteredTodayAndNotExited(
            @Param("licensePlate") String licensePlate,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );


    @Query("SELECT v FROM Vehicle v WHERE v.licensePlate = :licensePlate AND v.exitTime IS NULL")
    Vehicle findByLicensePlateAndExitTimeIsNull(@Param("licensePlate") String licensePlate);


}
