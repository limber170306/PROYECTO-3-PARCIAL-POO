package com;

import com.controller.VehicleController;
import com.database.MongoConnection;
import com.model.repository.MongoVehicleRepository;
import com.model.service.VehicleService;
import com.view.VehicleView;

public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando aplicación de gestión de vehículos...");

        try {
            MongoConnection.getInstance();
            System.out.println("Conexión a MongoDB establecida.");

            MongoVehicleRepository repository = new MongoVehicleRepository();
            VehicleService service = new VehicleService(repository);
            VehicleController controller = new VehicleController(service);

            VehicleView view = new VehicleView(controller);

            System.out.println("Aplicación iniciada correctamente.");
        } catch (Exception e) {
            System.err.println("Error al iniciar la aplicación: " + e.getMessage());
            e.printStackTrace();
        }
    }
}