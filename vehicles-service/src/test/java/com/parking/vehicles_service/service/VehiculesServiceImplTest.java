package com.parking.vehicles_service.service;

import com.parking.vehicles_service.model.Vehicule;
import com.parking.vehicles_service.repository.VehiculeRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import static org.mockito.Mockito.verify;

@SpringBootTest
public class VehiculesServiceImplTest {

    @Mock
    private VehiculeRepository vehiculeRepository;

    @InjectMocks
    private VehiculesServiceImpl underTest;

    @Test
    public void tryToAddVehicule(){
        Vehicule vehicule = new Vehicule();
        vehicule.setLicensePlate("HRO204");
        vehicule.setBrand("Peugeot");
        underTest.addVehicule(vehicule);
        verify(vehiculeRepository).save(vehicule);
    }

}
