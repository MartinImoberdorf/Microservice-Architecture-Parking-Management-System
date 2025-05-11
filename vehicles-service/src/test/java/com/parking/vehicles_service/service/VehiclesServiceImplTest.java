package com.parking.vehicles_service.service;

import com.parking.vehicles_service.model.dto.SpotRequestDTO;
import com.parking.vehicles_service.model.entity.Vehicle;
import com.parking.vehicles_service.repository.VehicleRepository;
import com.parking.vehicles_service.service.client.ParkingSpotClientFeign;
import org.webjars.NotFoundException;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class VehiclesServiceImplTest {

    @Mock
    private VehicleRepository vehicleRepository; // Mockito no funciona con el @Autowired

    @Mock
    private ParkingSpotClientFeign parkingSpotClientFeign;

    @InjectMocks
    private VehiclesServiceImpl underTest;

    // Test para intentar add un vehiculo
    @Test
    public void tryToAddVehicle(){
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate("HRO204");
        vehicle.setBrand("Honda");
        assertThat(vehicle.getLicensePlate()).isNotBlank().hasSizeBetween(1, 50);;
        assertThat(vehicle.getBrand()).isNotBlank().hasSizeBetween(1, 50);;
        underTest.addVehicle(vehicle);
        verify(vehicleRepository).save(vehicle);
    }

    // Test de tratar de add un vehiculo sin brand
    @Test
    public void tryToAddVehicleWithoutBrand(){
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate("HRS294");
        // Verificar que se lanza una excepción especificada en IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> underTest.addVehicle(vehicle));

        // aseguramos q no guarda el vehicle
        verify(vehicleRepository, never()).save(any());
    }

    // Test de tratar de add un vehiculo sin LicensePlate
    @Test
    public void tryToAddVehicleWithoutLicensePlate(){
        Vehicle vehicle = new Vehicle();
        vehicle.setBrand("Toyota");
        // Verificar que se lanza una excepción especificada en IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> underTest.addVehicle(vehicle));

        // aseguramos q no guarda el vehicule
        verify(vehicleRepository, never()).save(any());
    }

    // Test de encontrar un vehiculo por patente
    @Test
    public void findVehicleByLicensePlateSuccess() {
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

    // Test de no encontrar un vehiculo por patente
    @Test
    public void findVehicleByLicensePlateUnsuccess(){
        when(vehicleRepository.findVehicleByLicensePlate("ZZZ999"))
                .thenReturn(Collections.emptyList());

        List<Vehicle> found = underTest.findVehicleByLicensePlate("ZZZ999");

        assertThat(found).isEmpty();
    }

    @Test
    public void tryToReleaseVehicle_shouldReleaseAndUpdateVehicle_whenVehicleFound(){;
        String plate = "HRO204";

        // Creamos un vehículo que está actualmente en el estacionamiento (sin exitTime)
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate(plate);
        vehicle.setEntryTime(LocalDateTime.now().minusHours(1));
        vehicle.setExitTime(null);

        // Simulamos que el repositorio devuelve ese vehículo cuando se busca por placa y sin exitTime
        when(vehicleRepository.findByLicensePlateAndExitTimeIsNull(plate))
                .thenReturn(vehicle);

        // Simulamos que el cliente Feign devuelve el número de lugar correspondiente a la placa
        when(parkingSpotClientFeign.getSpotNumberByVehiclePlate(plate))
                .thenReturn(5); // Lugar de estacionamiento #5

        // Act - Ejecutamos la lógica del método
        Vehicle result = underTest.releaseVehicle(plate);

        // Assert - Verificaciones
        // Verificamos que el exitTime fue seteado (es decir, se marcó la salida)
        assertThat(result.getExitTime()).isNotNull();

        // Verificamos que el repositorio fue consultado correctamente
        verify(vehicleRepository).findByLicensePlateAndExitTimeIsNull(plate);

        // Verificamos que el vehículo fue actualizado/guardado
        verify(vehicleRepository).save(vehicle);

        // Verificamos que se consultó el número de lugar a través del Feign client
        verify(parkingSpotClientFeign).getSpotNumberByVehiclePlate(plate);

        // Verificamos que se pidió liberar el lugar de estacionamiento con algún DTO (aún sin validar su contenido)
        verify(parkingSpotClientFeign).releaseSpot(any(SpotRequestDTO.class));
    }

    @Test
    void releaseVehicle_shouldThrowException_whenVehicleNotFound() {
        String plate = "HRO204";

        when(vehicleRepository.findByLicensePlateAndExitTimeIsNull(plate)).thenReturn(null);

        assertThatThrownBy(() -> underTest.releaseVehicle(plate))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining("Vehicle not found with license plate: " + plate);

        verify(vehicleRepository).findByLicensePlateAndExitTimeIsNull(plate);
        verifyNoMoreInteractions(vehicleRepository, parkingSpotClientFeign);
    }

    @Test
    public void shouldGetAllVehicles(){
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate("HRO204");
        vehicle.setBrand("Peugeot");

        when(vehicleRepository.findAll()).thenReturn(List.of(vehicle));
        List<Vehicle> vehicles = underTest.getAllVehicles();
        verify(vehicleRepository).findAll();

        assertThat(vehicles).isNotEmpty();
        assertThat(vehicles).hasSize(1);
        assertThat(vehicles.get(0).getLicensePlate()).isEqualTo("HRO204");
        assertThat(vehicles.get(0).getBrand()).isEqualTo("Peugeot");
    }

    @Test
    void releaseVehicle_shouldThrowException_whenVehicleNotExists(){
        String plate = "HRO204";
        when(vehicleRepository.findByLicensePlateAndExitTimeIsNull(plate)).thenReturn(null);
        assertThatThrownBy(() -> underTest.releaseVehicle(plate))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining("Vehicle not found with license plate: " + plate);
        verify(vehicleRepository, never()).save(any());
    }

    // Herramientas de prueba de carga: Apache JMeter https://www.youtube.com/watch?v=uguvCxejOJM
    // Ver pruebas de concurrencia
    // pueden ser complejas, pero son muy importantes en sistemas donde varias solicitudes
    // pueden acceder a los mismos recursos al mismo tiempo.
    // Usar ExecutorService para crear múltiples hilos concurrentes en las pruebas

    // Pruebas de integración y flujo completo

    //Funcionalidad de wasRegisteredToday.

    //Errores del cliente Feign: Simular fallos del cliente externo y asegurar que el
    // servicio maneje esas situaciones.


    // Persistencia: Asegúrate de que la información se guarde correctamente y se actualice en el repositorio.

}
