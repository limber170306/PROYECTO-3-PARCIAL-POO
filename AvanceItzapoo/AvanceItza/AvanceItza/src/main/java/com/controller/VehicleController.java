package com.controller;

import com.model.entity.Vehicle;
import com.model.service.VehicleService;
import java.util.List;

public class VehicleController {
    private VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    public void addVehicle(String type, String plate, String brand, double price) {
        service.registerVehicle(type, plate, brand, price);
    }

    public List<Vehicle> getAllVehicles() {
        return service.getAllVehicles();
    }

    public Vehicle getVehicleByPlate(String plate) {
        return service.findVehicleByPlate(plate);
    }

    public List<Vehicle> getVehiclesByType(String type) {
        return service.getVehiclesByType(type);
    }

    public void updateVehicle(String plate, String brand, double price) {
        service.updateVehicle(plate, brand, price);
    }

    public void removeVehicle(String plate) {
        service.deleteVehicle(plate);
    }

    public double calculateRentalCost(String plate, int days) {
        Vehicle vehicle = service.findVehicleByPlate(plate);
        if (vehicle != null) {
            return vehicle.getPrice() * days;
        }
        return 0.0;
    }
}