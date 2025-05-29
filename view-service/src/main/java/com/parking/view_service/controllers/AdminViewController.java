package com.parking.view_service.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/view")
public class AdminViewController {

    @GetMapping("/admin")
    public String admin(){
        return "admin home";
    }
}
