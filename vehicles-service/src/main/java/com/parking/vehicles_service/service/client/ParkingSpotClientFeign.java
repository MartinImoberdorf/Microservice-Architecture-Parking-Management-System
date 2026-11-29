package com.parking.vehicles_service.service.client;



import com.parking.vehicles_service.model.dto.SpotRequestDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "parking-service", url = "${PARKING_SERVICE_URL:http://localhost:8091}")
public interface ParkingSpotClientFeign {
    @PutMapping("/api/v1/internal/parkingSpots/release")
    void releaseSpot(@RequestBody SpotRequestDTO request);

    @GetMapping("/api/v1/internal/parkingSpots/spot-number/{plate}")
    Integer getSpotNumberByVehiclePlate(@PathVariable("plate") String vehiclePlate);
}

