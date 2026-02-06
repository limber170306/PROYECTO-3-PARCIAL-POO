package com.model.repository;

import com.database.MongoConnection;
import com.model.entity.Vehicle;
import com.model.factory.ConcreteVehicleFactory;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class MongoVehicleRepository implements VehicleRepository {
    private MongoCollection<Document> collection;

    public MongoVehicleRepository() {
        collection = MongoConnection.getInstance()
                .getDatabase()
                .getCollection("vehicles", Document.class);
    }

    @Override
    public void save(Vehicle vehicle) {
        Document doc = new Document("plate", vehicle.getPlate())
                .append("brand", vehicle.getBrand())
                .append("price", vehicle.getPrice())
                .append("type", vehicle.getType());
        collection.insertOne(doc);
    }

    @Override
    public List<Vehicle> findAll() {
        List<Vehicle> list = new ArrayList<>();
        ConcreteVehicleFactory factory = new ConcreteVehicleFactory();

        for (Document doc : collection.find()) {
            String type = doc.getString("type");
            String plate = doc.getString("plate");
            String brand = doc.getString("brand");
            Double price = doc.getDouble("price");

            if (type != null && plate != null && brand != null && price != null) {
                Vehicle vehicle = factory.createVehicle(type);
                vehicle.setPlate(plate);
                vehicle.setBrand(brand);
                vehicle.setPrice(price);
                list.add(vehicle);
            }
        }
        return list;
    }

    @Override
    public void update(String plate, Vehicle vehicle) {
        collection.updateOne(
                Filters.eq("plate", plate),
                Updates.combine(
                        Updates.set("brand", vehicle.getBrand()),
                        Updates.set("price", vehicle.getPrice()),
                        Updates.set("type", vehicle.getType())
                )
        );
    }

    @Override
    public void delete(String plate) {
        collection.deleteOne(Filters.eq("plate", plate));
    }

    public Vehicle findByPlate(String plate) {
        Document doc = collection.find(Filters.eq("plate", plate)).first();
        if (doc != null) {
            ConcreteVehicleFactory factory = new ConcreteVehicleFactory();
            Vehicle vehicle = factory.createVehicle(doc.getString("type"));
            vehicle.setPlate(doc.getString("plate"));
            vehicle.setBrand(doc.getString("brand"));
            vehicle.setPrice(doc.getDouble("price"));
            return vehicle;
        }
        return null;
    }
}