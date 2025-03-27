package com.parking.vehicles_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class VehiclesServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(VehiclesServiceApplication.class, args);
	}

}
