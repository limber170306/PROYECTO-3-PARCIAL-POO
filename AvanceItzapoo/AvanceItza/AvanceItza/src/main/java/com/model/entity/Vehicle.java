package com.model.entity;

public abstract class Vehicle {
    protected String plate;
    protected String brand;
    protected double price;

    public abstract String getType();

    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("Vehicle{plate='%s', brand='%s', price=%.2f, type='%s'}",
                plate, brand, price, getType());
    }
}