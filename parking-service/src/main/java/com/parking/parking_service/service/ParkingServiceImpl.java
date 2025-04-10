package com.parking.parking_service.service;

import com.parking.parking_service.model.dto.AssignSpotRequestDTO;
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
        ParkingSpot spot = new ParkingSpot(); // usamos el Parking del entity
        spot.setSpotNumber(createParkingSpotDTO.getSpotNumber()); // usamos los datos del DTO q necesitamos completar ahora
        spot.setStatus(SpotStatus.AVAILABLE); // usamos los datos del DTO q necesitamos completar ahora
        return parkingSpotRepository.save(spot);

        // verificar que no exista dicho spotNumber
        // agregar validaciones de entrada de datos
    }

    @Override
    @Transactional // porque modifica la BD
    public ParkingSpot assignSpot(AssignSpotRequestDTO assignSpotRequestDTO) {
        if(!vehicleClientFeign.isVehicleRegisteredToday(assignSpotRequestDTO.getVehiclePlate())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Vehiculo no registrado hoy");
        }
        ParkingSpot spot = parkingSpotRepository
                .findBySpotNumberAndStatus(assignSpotRequestDTO.getSpotNumber(),SpotStatus.AVAILABLE)
                .orElseThrow(() -> new RuntimeException("❌ No available spots."));

        spot.setStatus(SpotStatus.OCCUPIED);
        spot.setVehiclePlate(assignSpotRequestDTO.getVehiclePlate());
        spot.setEntryTime(LocalDateTime.now());

        // agregar que verifique q este registrado el vehicle
        // agregar validaciones de entrada de datos

        return parkingSpotRepository.save(spot);
    }

    @Override
    public List<ParkingSpot> getAllParkingSpot() {
        return parkingSpotRepository.findAll();
    }
}
