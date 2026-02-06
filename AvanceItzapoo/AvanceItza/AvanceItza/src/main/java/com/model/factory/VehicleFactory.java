package com.model.factory;

import com.model.entity.Vehicle;

public interface VehicleFactory {
    Vehicle createVehicle(String type);
}