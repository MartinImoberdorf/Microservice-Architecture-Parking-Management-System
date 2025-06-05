package com.parking.view_service.controllers;

import com.parking.view_service.model.dto.ParkingSpotDTO;
import com.parking.view_service.service.user.client.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/view")
public class UserViewController {

    @Autowired
    private UserServiceImpl userService;

    @GetMapping("/user")
    public List<ParkingSpotDTO> user(){
        return userService.getParkingSpots();
    }
}
