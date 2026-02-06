package com.model.factory;

import com.model.entity.Car;
import com.model.entity.Motorcycle;
import com.model.entity.Vehicle;

public class ConcreteVehicleFactory implements VehicleFactory {
    @Override
    public Vehicle createVehicle(String type) {
        if ("Car".equalsIgnoreCase(type)) {
            return new Car();
        } else if ("Motorcycle".equalsIgnoreCase(type)) {
            return new Motorcycle();
        } else {
            throw new IllegalArgumentException("Tipo no válido: " + type);
        }
    }
}