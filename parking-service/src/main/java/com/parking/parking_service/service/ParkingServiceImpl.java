package com.parking.parking_service.service;

import com.parking.parking_service.model.dto.SpotRequestDTO;
import com.parking.parking_service.model.dto.CreateParkingSpotDTO;
import com.parking.parking_service.model.entities.ParkingSpot;
import com.parking.parking_service.model.enums.SpotStatus;
import com.parking.parking_service.repository.ParkingSpotRepository;
import com.parking.parking_service.service.client.VehicleClientFeign;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ParkingServiceImpl implements ParkingSpotService{

    @Autowired
    private ParkingSpotRepository parkingSpotRepository;

    // Feign
    private final VehicleClientFeign vehicleClientFeign;

    public ParkingServiceImpl(VehicleClientFeign vehicleClient) {
        this.vehicleClientFeign = vehicleClient;
    }


    @Override
    public  ParkingSpot addParkingSpot(CreateParkingSpotDTO createParkingSpotDTO) {
        if (parkingSpotRepository.existsBySpotNumber(createParkingSpotDTO.getSpotNumber())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Spot number already exists.");
        }
        try {
            ParkingSpot spot = new ParkingSpot(); // usamos el Parking del entity
            spot.setSpotNumber(createParkingSpotDTO.getSpotNumber()); // usamos los datos del DTO q necesitamos completar ahora
            spot.setStatus(SpotStatus.AVAILABLE); // usamos los datos del DTO q necesitamos completar ahora
            return parkingSpotRepository.save(spot);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // verificar que no exista dicho spotNumber
        // agregar validaciones de entrada de datos
    }

    @Override
    @Transactional // porque modifica la BD
    public ParkingSpot assignSpot(SpotRequestDTO spotRequestDTO) {
        // Verificar si el vehículo está registrado hoy y que no se haya asignado a otro spot previamente
        if (!vehicleClientFeign.isVehicleRegisteredToday(spotRequestDTO.getVehiclePlate())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The vehicle is not registered today.");
        }
        if (parkingSpotRepository.existsByVehiclePlate(spotRequestDTO.getVehiclePlate())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The vehicle has already been assigned a spot.");
        }

        // Buscar el spot disponible con el número especificado
        ParkingSpot spot = parkingSpotRepository
                .findBySpotNumberAndStatus(spotRequestDTO.getSpotNumber(), SpotStatus.AVAILABLE)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No available spots."));

        // Actualizar los datos del spot
        spot.setStatus(SpotStatus.OCCUPIED);
        spot.setVehiclePlate(spotRequestDTO.getVehiclePlate());
        spot.setEntryTime(LocalDateTime.now());

        // Guardar los cambios en la base de datos
        return parkingSpotRepository.save(spot);
}

    @Override
    public List<ParkingSpot> getAllParkingSpot() {
        return parkingSpotRepository.findAll();
    }

    @Override
    public ParkingSpot releaseSpot(SpotRequestDTO spotRequestDTO) {
        ParkingSpot spot = parkingSpotRepository
                .findBySpotNumberAndStatusAndPlate(spotRequestDTO.getSpotNumber(),SpotStatus.OCCUPIED, spotRequestDTO.getVehiclePlate())
                .orElseThrow(() -> new RuntimeException("❌ Vehicled don't find"));

        spot.setStatus(SpotStatus.AVAILABLE);
        spot.setVehiclePlate(null);
        spot.setEntryTime(null);

        return parkingSpotRepository.save(spot);

    }

    @Override
    public Integer getSpotNumberByVehiclePlate(String vehiclePlate) {
        return parkingSpotRepository.findSpotNumberByVehiclePlate(vehiclePlate)
                .orElseThrow(() -> new RuntimeException("No spot found for vehicle plate: " + vehiclePlate));
    }
}
