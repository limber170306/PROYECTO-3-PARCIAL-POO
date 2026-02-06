package com.model.service;

import com.model.entity.Vehicle;
import com.model.factory.VehicleFactory;
import com.model.factory.ConcreteVehicleFactory;
import com.model.repository.VehicleRepository;
import java.util.List;
import java.util.stream.Collectors;

public class VehicleService {
    private VehicleRepository repository;
    private VehicleFactory factory;

    public VehicleService(VehicleRepository repository) {
        this.repository = repository;
        this.factory = new ConcreteVehicleFactory();
    }

    public void registerVehicle(String type, String plate, String brand, double price) {
        Vehicle existing = findVehicleByPlate(plate);
        if (existing != null) {
            throw new IllegalArgumentException("Ya existe un vehículo con la placa: " + plate);
        }

        Vehicle vehicle = factory.createVehicle(type);
        vehicle.setPlate(plate);
        vehicle.setBrand(brand);
        vehicle.setPrice(price);
        repository.save(vehicle);
    }

    public List<Vehicle> getAllVehicles() {
        return repository.findAll();
    }

    public Vehicle findVehicleByPlate(String plate) {
        List<Vehicle> vehicles = repository.findAll();
        return vehicles.stream()
                .filter(v -> v.getPlate() != null && v.getPlate().equalsIgnoreCase(plate))
                .findFirst()
                .orElse(null);
    }

    public void updateVehicle(String plate, String brand, double price) {
        Vehicle vehicle = findVehicleByPlate(plate);
        if (vehicle == null) {
            throw new IllegalArgumentException("No existe vehículo con placa: " + plate);
        }
        vehicle.setBrand(brand);
        vehicle.setPrice(price);
        repository.update(plate, vehicle);
    }

    public void deleteVehicle(String plate) {
        Vehicle vehicle = findVehicleByPlate(plate);
        if (vehicle == null) {
            throw new IllegalArgumentException("No existe vehículo con placa: " + plate);
        }
        repository.delete(plate);
    }

    public List<Vehicle> getVehiclesByType(String type) {
        List<Vehicle> vehicles = repository.findAll();
        return vehicles.stream()
                .filter(v -> v.getType() != null && v.getType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }
}