package com.parking.view_service.service.user.client;

import com.parking.view_service.model.dto.ParkingSpotDTO;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl {

    private final UserClientFeign userClientFeign;

    public UserServiceImpl(UserClientFeign userClientFeign) {
        this.userClientFeign = userClientFeign;
    }


    public List<ParkingSpotDTO> getParkingSpots() {
        return userClientFeign.getAllParkingSpot();
    }
}
