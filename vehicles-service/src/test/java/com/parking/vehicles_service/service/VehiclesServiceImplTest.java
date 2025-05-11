package com.parking.vehicles_service.service;

import com.parking.vehicles_service.model.entity.Vehicle;
import com.parking.vehicles_service.repository.VehicleRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@SpringBootTest
public class VehiclesServiceImplTest {

    @Mock
    private VehicleRepository vehicleRepository;

    @InjectMocks
    private VehiclesServiceImpl underTest;

    // Test para intentar add un vehiculo
    @Test
    @Disabled
    public void tryToAddVehicle(){
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate("HRO204");
        vehicle.setBrand("Peugeot");
        underTest.addVehicle(vehicle);
        verify(vehicleRepository).save(vehicle);
    }

    // Test de tratar de add un vehiculo sin brand
    @Test
    public void addVehicleWithoutBrand(){
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate("HRS294");
        // Verificar que se lanza una excepción especificada en IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> underTest.addVehicle(vehicle));

        // aseguramos q no guarda el vehicle
        verify(vehicleRepository, never()).save(any());
    }

    // Test de tratar de add un vehiculo sin LicensePlate
    @Test
    public void addVehicleWithoutLicensePlate(){
        Vehicle vehicle = new Vehicle();
        vehicle.setBrand("Toyota");
        // Verificar que se lanza una excepción especificada en IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> underTest.addVehicle(vehicle));

        // aseguramos q no guarda el vehicule
        verify(vehicleRepository, never()).save(any());
    }

    // Test de encontrar un vehiculo por patente
    @Test
    public void FindVehicleByLicensePlateSuccess() {
        String licensePlate = "HRO204";
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate(licensePlate);
        vehicle.setBrand("Peugeot");

        // Simulamos el comportamiento del repositorio
        when(vehicleRepository.findVehicleByLicensePlate(licensePlate)).thenReturn(List.of(vehicle));

        List<Vehicle> foundVehicles = underTest.findVehicleByLicensePlate(licensePlate);

        // Verificamos que el método del repositorio fue llamado
        verify(vehicleRepository).findVehicleByLicensePlate(licensePlate);

        // Verificamos que el vehiculo encontrado es el esperado
        assertEquals(1, foundVehicles.size());
        assertEquals(vehicle, foundVehicles.get(0));
    }

    // FindVehicleByLicensePlateUnsuccess
    // NotVehiculesYet()
}
