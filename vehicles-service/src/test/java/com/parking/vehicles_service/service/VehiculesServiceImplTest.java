package com.parking.vehicles_service.service;

import com.parking.vehicles_service.model.Vehicule;
import com.parking.vehicles_service.repository.VehiculeRepository;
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
public class VehiculesServiceImplTest {

    @Mock
    private VehiculeRepository vehiculeRepository;

    @InjectMocks
    private VehiculesServiceImpl underTest;

    // Test para intentar add un vehiculo
    @Test
    public void tryToAddVehicule(){
        Vehicule vehicule = new Vehicule();
        vehicule.setLicensePlate("HRO204");
        vehicule.setBrand("Peugeot");
        underTest.addVehicule(vehicule);
        verify(vehiculeRepository).save(vehicule);
    }

    // Test de tratar de add un vehiculo sin brand
    @Test
    public void addVehiculeWithoutBrand(){
        Vehicule vehicule = new Vehicule();
        vehicule.setLicensePlate("HRS294");
        // Verificar que se lanza una excepción especificada en IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> underTest.addVehicule(vehicule));

        // aseguramos q no guarda el vehicule
        verify(vehiculeRepository, never()).save(any());
    }

    // Test de tratar de add un vehiculo sin LicensePlate
    @Test
    public void addVehiculeWithoutLicensePlate(){
        Vehicule vehicule = new Vehicule();
        vehicule.setBrand("Toyota");
        // Verificar que se lanza una excepción especificada en IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> underTest.addVehicule(vehicule));

        // aseguramos q no guarda el vehicule
        verify(vehiculeRepository, never()).save(any());
    }

    // Test de encontrar un vehiculo por patente
    @Test
    public void FindVehiculeByLicensePlateSuccess() {
        String licensePlate = "HRO204";
        Vehicule vehicule = new Vehicule();
        vehicule.setLicensePlate(licensePlate);
        vehicule.setBrand("Peugeot");

        // Simulamos el comportamiento del repositorio
        when(vehiculeRepository.findVehiculeByLicensePlate(licensePlate)).thenReturn(List.of(vehicule));

        List<Vehicule> foundVehicules = underTest.findVehiculeByLicensePlate(licensePlate);

        // Verificamos que el método del repositorio fue llamado
        verify(vehiculeRepository).findVehiculeByLicensePlate(licensePlate);

        // Verificamos que el vehiculo encontrado es el esperado
        assertEquals(1, foundVehicules.size());
        assertEquals(vehicule, foundVehicules.get(0));
    }
}
