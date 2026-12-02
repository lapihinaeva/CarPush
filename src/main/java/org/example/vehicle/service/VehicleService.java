package org.example.vehicle.service;

import org.example.vehicle.dto.VehicleRequest;
import org.example.vehicle.entity.Vehicle;
import org.example.vehicle.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public Optional<Vehicle> getByUserId(Long userId) {
        return vehicleRepository.findByUserId(userId);
    }

    public void saveOrUpdateVehicle(Long userId, VehicleRequest request) {
        Vehicle vehicle = vehicleRepository.findByUserId(userId).orElseGet(Vehicle::new);

        vehicle.setUserId(userId);
        vehicle.setBrand(request.getBrand());
        vehicle.setModel(request.getModel());
        vehicle.setYear(request.getYear());
        vehicle.setPlateNumber(request.getPlateNumber());
        vehicle.setVin(request.getVin());


        vehicleRepository.save(vehicle);
    }
}