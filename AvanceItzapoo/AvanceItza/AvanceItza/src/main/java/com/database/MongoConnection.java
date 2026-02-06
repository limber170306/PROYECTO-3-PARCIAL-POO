package com.database;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoConnection {

    private static MongoConnection instance;
    private MongoDatabase database;

    private MongoConnection() {
        try {
            String uri = System.getenv("MONGO_URI");
            if (uri == null || uri.trim().isEmpty()) {
                uri = "mongodb+srv://jpsanchez20:jpsanchez20@almacen.91ynokx.mongodb.net/devrental?retryWrites=true&w=majority&appName=Almacen";
            }
            MongoClient client = MongoClients.create(uri);
            database = client.getDatabase("devrental");
            System.out.println("Conectado a MongoDB Atlas: " + database.getName());
        } catch (Exception e) {
            throw new RuntimeException("Error de conexión a MongoDB", e);
        }
    }

    public static MongoConnection getInstance() {
        if (instance == null) {
            instance = new MongoConnection();
        }
        return instance;
    }

    public MongoDatabase getDatabase() {
        return database;
    }
}