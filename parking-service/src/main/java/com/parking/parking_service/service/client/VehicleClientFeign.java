package com.parking.parking_service.service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "vehicles-service", url = "http://localhost:8090")
public interface VehicleClientFeign {

    @GetMapping("/api/v1/internal/vehicles/activeToday/{licensePlate}")
    boolean isVehicleRegisteredToday(@PathVariable String licensePlate);

}
