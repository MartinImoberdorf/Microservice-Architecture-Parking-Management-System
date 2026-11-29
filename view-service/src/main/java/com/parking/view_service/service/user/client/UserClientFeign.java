package com.parking.view_service.service.user.client;

import com.parking.view_service.model.dto.ParkingSpotDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "parking-service", url = "${PARKING_SERVICE_URL:http://localhost:8091}")
public interface UserClientFeign {

    @GetMapping("/api/v1/parkingSpots")
    List<ParkingSpotDTO> getAllParkingSpot();

}
