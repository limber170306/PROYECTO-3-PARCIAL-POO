package com.view;

import com.controller.VehicleController;
import com.model.entity.Vehicle;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class VehicleView extends JFrame {
    private VehicleController controller;
    private JTextArea textArea;
    private JTextField typeField, plateField, brandField, priceField;
    private JButton updateButton;

    public VehicleView(VehicleController controller) {
        this.controller = controller;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Sistema de Gestión de Vehículos - CRUD Completo");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Panel de entrada de datos
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Datos del Vehículo"));
        inputPanel.setPreferredSize(new Dimension(800, 150));

        inputPanel.add(new JLabel("Tipo (Car/Motorcycle):", SwingConstants.RIGHT));
        typeField = new JTextField();
        inputPanel.add(typeField);

        inputPanel.add(new JLabel("Placa:", SwingConstants.RIGHT));
        plateField = new JTextField();
        inputPanel.add(plateField);

        inputPanel.add(new JLabel("Marca:", SwingConstants.RIGHT));
        brandField = new JTextField();
        inputPanel.add(brandField);

        inputPanel.add(new JLabel("Precio por día:", SwingConstants.RIGHT));
        priceField = new JTextField();
        inputPanel.add(priceField);

        // Panel para botones de acción rápida
        JPanel quickActionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        quickActionPanel.setBorder(BorderFactory.createTitledBorder("Acciones Rápidas"));

        JButton clearButton = new JButton("Limpiar");
        clearButton.addActionListener(e -> clearFields());
        clearButton.setToolTipText("Limpiar campos de entrada");
        quickActionPanel.add(clearButton);

        JButton loadButton = new JButton("Cargar para Editar");
        loadButton.addActionListener(e -> loadVehicleForEdit());
        loadButton.setToolTipText("Buscar vehículo por placa para editar");
        quickActionPanel.add(loadButton);

        inputPanel.add(new JLabel("Acciones:", SwingConstants.RIGHT));
        inputPanel.add(quickActionPanel);

        // Panel superior que contiene inputPanel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        // Área de texto para resultados
        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Resultados"));
        add(scrollPane, BorderLayout.CENTER);

        // Panel de botones CRUD (organizado en dos filas)
        JPanel buttonPanel = new JPanel(new GridLayout(2, 4, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Primera fila de botones
        JButton addButton = new JButton("Agregar (Create)");
        addButton.addActionListener(e -> addVehicle());
        addButton.setBackground(new Color(50, 150, 50));
        addButton.setForeground(Color.WHITE);
        addButton.setToolTipText("Agregar nuevo vehículo");
        buttonPanel.add(addButton);

        JButton listButton = new JButton("Listar Todos (Read)");
        listButton.addActionListener(e -> listAllVehicles());
        listButton.setBackground(new Color(50, 100, 200));
        listButton.setForeground(Color.WHITE);
        listButton.setToolTipText("Mostrar todos los vehículos");
        buttonPanel.add(listButton);

        JButton findButton = new JButton("Buscar por Placa (Read)");
        findButton.addActionListener(e -> findVehicle());
        findButton.setBackground(new Color(50, 100, 200));
        findButton.setForeground(Color.WHITE);
        findButton.setToolTipText("Buscar vehículo específico");
        buttonPanel.add(findButton);

        updateButton = new JButton("Actualizar (Update)");
        updateButton.addActionListener(e -> updateVehicle());
        updateButton.setEnabled(false);
        updateButton.setBackground(new Color(200, 150, 50));
        updateButton.setForeground(Color.WHITE);
        updateButton.setToolTipText("Actualizar vehículo cargado");
        buttonPanel.add(updateButton);

        // Segunda fila de botones
        JButton deleteButton = new JButton("Eliminar (Delete)");
        deleteButton.addActionListener(e -> deleteVehicle());
        deleteButton.setBackground(new Color(200, 50, 50));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setToolTipText("Eliminar vehículo");
        buttonPanel.add(deleteButton);

        JButton byTypeButton = new JButton("Filtrar por Tipo");
        byTypeButton.addActionListener(e -> filterByType());
        byTypeButton.setBackground(new Color(100, 100, 200));
        byTypeButton.setForeground(Color.WHITE);
        byTypeButton.setToolTipText("Mostrar vehículos por tipo");
        buttonPanel.add(byTypeButton);

        JButton calculateButton = new JButton("Calcular Alquiler");
        calculateButton.addActionListener(e -> calculateRental());
        calculateButton.setBackground(new Color(100, 150, 100));
        calculateButton.setForeground(Color.WHITE);
        calculateButton.setToolTipText("Calcular costo de alquiler");
        buttonPanel.add(calculateButton);

        JButton exitButton = new JButton("Salir");
        exitButton.addActionListener(e -> System.exit(0));
        exitButton.setBackground(new Color(100, 100, 100));
        exitButton.setForeground(Color.WHITE);
        exitButton.setToolTipText("Salir de la aplicación");
        buttonPanel.add(exitButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // Centrar ventana
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addVehicle() {
        try {
            String type = typeField.getText().trim();
            String plate = plateField.getText().trim();
            String brand = brandField.getText().trim();
            String priceText = priceField.getText().trim();

            if (type.isEmpty() || plate.isEmpty() || brand.isEmpty() || priceText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double price = Double.parseDouble(priceText);

            if (!type.equalsIgnoreCase("Car") && !type.equalsIgnoreCase("Motorcycle")) {
                JOptionPane.showMessageDialog(this, "Tipo debe ser 'Car' o 'Motorcycle'", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            controller.addVehicle(type, plate, brand, price);
            textArea.append("✓ Vehículo agregado: " + plate + "\n");
            clearFields();
            updateButton.setEnabled(false);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Precio debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void listAllVehicles() {
        List<Vehicle> vehicles = controller.getAllVehicles();
        textArea.setText("=== LISTA COMPLETA DE VEHÍCULOS ===\n");
        textArea.append("========================================\n");
        if (vehicles.isEmpty()) {
            textArea.append("No hay vehículos registrados.\n");
        } else {
            textArea.append(String.format("%-15s %-15s %-20s %-10s\n", "PLACA", "TIPO", "MARCA", "PRECIO"));
            textArea.append(String.format("%-15s %-15s %-20s %-10s\n",
                    "---------------", "---------------", "--------------------", "----------"));
            for (Vehicle vehicle : vehicles) {
                textArea.append(String.format("%-15s %-15s %-20s $%-9.2f\n",
                        vehicle.getPlate(),
                        vehicle.getType(),
                        vehicle.getBrand(),
                        vehicle.getPrice()));
            }
        }
        textArea.append("\nTotal: " + vehicles.size() + " vehículo(s)\n");
    }

    private void findVehicle() {
        String plate = JOptionPane.showInputDialog(this, "Ingrese la placa a buscar:");
        if (plate != null && !plate.trim().isEmpty()) {
            Vehicle vehicle = controller.getVehicleByPlate(plate.trim());
            if (vehicle != null) {
                textArea.setText("=== VEHÍCULO ENCONTRADO ===\n");
                textArea.append("Placa:     " + vehicle.getPlate() + "\n");
                textArea.append("Tipo:      " + vehicle.getType() + "\n");
                textArea.append("Marca:     " + vehicle.getBrand() + "\n");
                textArea.append("Precio:    $" + String.format("%.2f", vehicle.getPrice()) + "\n");

                // Mostrar en campos para posible edición
                typeField.setText(vehicle.getType());
                plateField.setText(vehicle.getPlate());
                brandField.setText(vehicle.getBrand());
                priceField.setText(String.valueOf(vehicle.getPrice()));
                plateField.setEditable(false);
                updateButton.setEnabled(true);
            } else {
                textArea.setText("❌ Vehículo no encontrado.\n");
            }
        }
    }

    private void loadVehicleForEdit() {
        String plate = JOptionPane.showInputDialog(this, "Ingrese la placa del vehículo a editar:");
        if (plate != null && !plate.trim().isEmpty()) {
            Vehicle vehicle = controller.getVehicleByPlate(plate.trim());
            if (vehicle != null) {
                typeField.setText(vehicle.getType());
                plateField.setText(vehicle.getPlate());
                brandField.setText(vehicle.getBrand());
                priceField.setText(String.valueOf(vehicle.getPrice()));

                plateField.setEditable(false);
                updateButton.setEnabled(true);

                textArea.setText("✓ Vehículo cargado para edición:\n");
                textArea.append("Placa: " + vehicle.getPlate() + "\n");
                textArea.append("Modifique los campos y haga clic en 'Actualizar'\n");
            } else {
                JOptionPane.showMessageDialog(this, "Vehículo no encontrado", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void updateVehicle() {
        try {
            String type = typeField.getText().trim();
            String plate = plateField.getText().trim();
            String brand = brandField.getText().trim();
            String priceText = priceField.getText().trim();

            if (brand.isEmpty() || priceText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Marca y Precio son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double price = Double.parseDouble(priceText);

            int confirm = JOptionPane.showConfirmDialog(this,
                    "¿Actualizar vehículo " + plate + "?\nNueva marca: " + brand + "\nNuevo precio: $" + price,
                    "Confirmar actualización", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                controller.updateVehicle(plate, brand, price);
                textArea.append("✓ Vehículo actualizado: " + plate + "\n");
                clearFields();
                updateButton.setEnabled(false);
                plateField.setEditable(true);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Precio debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteVehicle() {
        String plate = JOptionPane.showInputDialog(this, "Ingrese la placa a eliminar:");
        if (plate != null && !plate.trim().isEmpty()) {
            Vehicle vehicle = controller.getVehicleByPlate(plate.trim());
            if (vehicle == null) {
                JOptionPane.showMessageDialog(this, "Vehículo no encontrado", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                    "¿Está seguro de eliminar el vehículo?\n" +
                            "Placa: " + vehicle.getPlate() + "\n" +
                            "Tipo: " + vehicle.getType() + "\n" +
                            "Marca: " + vehicle.getBrand(),
                    "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                controller.removeVehicle(plate);
                textArea.append("✗ Vehículo eliminado: " + plate + "\n");

                if (plate.equals(plateField.getText().trim())) {
                    clearFields();
                    updateButton.setEnabled(false);
                    plateField.setEditable(true);
                }
            }
        }
    }

    private void filterByType() {
        String[] options = {"Car", "Motorcycle"};
        String type = (String) JOptionPane.showInputDialog(this,
                "Seleccione el tipo de vehículo:",
                "Filtrar por Tipo",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);

        if (type != null) {
            List<Vehicle> vehicles = controller.getVehiclesByType(type);
            textArea.setText("=== VEHÍCULOS TIPO: " + type.toUpperCase() + " ===\n");
            textArea.append("================================\n");
            if (vehicles.isEmpty()) {
                textArea.append("No hay vehículos de tipo " + type + "\n");
            } else {
                textArea.append(String.format("%-15s %-20s %-10s\n", "PLACA", "MARCA", "PRECIO"));
                textArea.append(String.format("%-15s %-20s %-10s\n",
                        "---------------", "--------------------", "----------"));
                for (Vehicle vehicle : vehicles) {
                    textArea.append(String.format("%-15s %-20s $%-9.2f\n",
                            vehicle.getPlate(),
                            vehicle.getBrand(),
                            vehicle.getPrice()));
                }
            }
            textArea.append("\nTotal: " + vehicles.size() + " vehículo(s)\n");
        }
    }

    private void calculateRental() {
        String plate = JOptionPane.showInputDialog(this, "Ingrese la placa del vehículo:");
        if (plate != null && !plate.trim().isEmpty()) {
            Vehicle vehicle = controller.getVehicleByPlate(plate.trim());
            if (vehicle != null) {
                String daysStr = JOptionPane.showInputDialog(this,
                        "Vehículo: " + vehicle.getPlate() + " - " + vehicle.getBrand() + "\n" +
                                "Precio por día: $" + vehicle.getPrice() + "\n\n" +
                                "Ingrese número de días:");

                if (daysStr != null && !daysStr.trim().isEmpty()) {
                    try {
                        int days = Integer.parseInt(daysStr.trim());
                        if (days <= 0) {
                            JOptionPane.showMessageDialog(this, "Los días deben ser mayores a 0", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        double cost = controller.calculateRentalCost(plate, days);
                        textArea.setText("=== CÁLCULO DE ALQUILER ===\n");
                        textArea.append("Vehículo:    " + vehicle.getPlate() + "\n");
                        textArea.append("Tipo:        " + vehicle.getType() + "\n");
                        textArea.append("Marca:       " + vehicle.getBrand() + "\n");
                        textArea.append("Precio/día:  $" + String.format("%.2f", vehicle.getPrice()) + "\n");
                        textArea.append("Días:        " + days + "\n");
                        textArea.append("--------------------------------\n");
                        textArea.append("TOTAL:       $" + String.format("%.2f", cost) + "\n");
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(this, "Ingrese un número válido de días", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Vehículo no encontrado", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearFields() {
        typeField.setText("");
        plateField.setText("");
        brandField.setText("");
        priceField.setText("");
        plateField.setEditable(true);
        updateButton.setEnabled(false);
        typeField.requestFocus();
    }
}