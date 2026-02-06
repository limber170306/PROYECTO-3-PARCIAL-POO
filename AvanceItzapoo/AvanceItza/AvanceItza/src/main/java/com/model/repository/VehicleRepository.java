package com.model.repository;

import com.model.entity.Vehicle;

import java.util.List;

public interface VehicleRepository {
    void save(Vehicle vehicle);
    List<Vehicle> findAll();
    void update(String plate, Vehicle vehicle);
    void delete(String plate);
}