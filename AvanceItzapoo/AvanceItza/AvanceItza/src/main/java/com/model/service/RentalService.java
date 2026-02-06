package com.model.service;

import com.model.entity.Vehicle;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class RentalService {
    private Map<String, RentalRecord> rentals;
    private VehicleService vehicleService;

    public RentalService(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
        this.rentals = new HashMap<>();
    }

    public boolean rentVehicle(String plate, String customerId, int days) {
        Vehicle vehicle = vehicleService.findVehicleByPlate(plate);
        if (vehicle != null && !rentals.containsKey(plate)) {
            double totalCost = vehicle.getPrice() * days;
            RentalRecord record = new RentalRecord(plate, customerId, new Date(), days, totalCost);
            rentals.put(plate, record);
            return true;
        }
        return false;
    }

    public boolean returnVehicle(String plate) {
        if (rentals.containsKey(plate)) {
            rentals.remove(plate);
            return true;
        }
        return false;
    }

    public double getRentalCost(String plate) {
        RentalRecord record = rentals.get(plate);
        return record != null ? record.getTotalCost() : 0.0;
    }

    private static class RentalRecord {
        private String plate;
        private String customerId;
        private Date rentalDate;
        private int days;
        private double totalCost;

        public RentalRecord(String plate, String customerId, Date rentalDate, int days, double totalCost) {
            this.plate = plate;
            this.customerId = customerId;
            this.rentalDate = rentalDate;
            this.days = days;
            this.totalCost = totalCost;
        }

        public double getTotalCost() {
            return totalCost;
        }
    }
}