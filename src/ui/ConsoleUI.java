// src/ui/ConsoleUI.java
package ui;

import service.PhotoRentalService;
import model.Camera;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ConsoleUI {
    private final PhotoRentalService rentalService;
    private final Scanner scanner;

    public ConsoleUI(PhotoRentalService rentalService) {
        this.rentalService = rentalService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=== SISTEMA DE ALQUILER FOTOEXPRES ===\n");

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Seleccione una opción: ");

            switch (choice) {
                case 1 -> listAvailableCameras();
                case 2 -> rentCamera();
                case 3 -> returnCamera();
                case 4 -> listRentedCameras();
                case 5 -> {
                    System.out.println("\n¡Gracias por usar FotoExpres!");
                    running = false;
                }
                default -> System.out.println("\nOpción no válida. Intente de nuevo.");
            }

            if (running) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    // Resto de los métodos de la interfaz de usuario...
    private void displayMainMenu() {
        System.out.println("\n=== MENÚ PRINCIPAL ===");
        System.out.println("1. Ver cámaras disponibles");
        System.out.println("2. Alquilar una cámara");
        System.out.println("3. Devolver una cámara");
        System.out.println("4. Ver cámaras alquiladas");
        System.out.println("5. Salir");
    }

    private void listAvailableCameras() {
        System.out.println("\n=== CÁMARAS DISPONIBLES ===");
        List<Camera> availableCameras = rentalService.getAvailableCameras();

        if (availableCameras.isEmpty()) {
            System.out.println("No hay cámaras disponibles en este momento.");
            return;
        }

        System.out.println("ID    | Marca       | Modelo         | Precio/día");
        System.out.println("------|-------------|----------------|------------");
        for (Camera camera : availableCameras) {
            System.out.printf("%-6s| %-12s| %-15s| $%.2f%n",
                    camera.getId(),
                    camera.getBrand(),
                    camera.getModel(),
                    camera.getRentalPricePerDay());
        }
    }

    private void rentCamera() {
        System.out.println("\n=== ALQUILAR CÁMARA ===");
        listAvailableCameras();

        String cameraId = getStringInput("\nIngrese el ID de la cámara que desea alquilar: ");
        String clientId = getStringInput("Ingrese su ID de cliente: ");

        if (rentalService.rentCamera(cameraId, clientId)) {
            System.out.println("¡Cámara alquilada con éxito!");
        } else {
            System.out.println("No se pudo completar el alquiler. Verifique los datos.");
        }
    }

    private void returnCamera() {
        System.out.println("\n=== DEVOLVER CÁMARA ===");
        String cameraId = getStringInput("Ingrese el ID de la cámara que desea devolver: ");

        if (rentalService.returnCamera(cameraId)) {
            System.out.println("Cámara devuelta con éxito.");
        } else {
            System.out.println("No se pudo procesar la devolución. Verifique el ID.");
        }
    }

    private void listRentedCameras() {
        System.out.println("\n=== CÁMARAS ALQUILADAS ===");
        var rentedCameras = rentalService.getRentedCameras();

        if (rentedCameras.isEmpty()) {
            System.out.println("No hay cámaras alquiladas actualmente.");
            return;
        }

        System.out.println("ID Cámara | ID Cliente | Fecha de alquiler | Fecha de vencimiento");
        System.out.println("----------|------------|-------------------|----------------------");
        for (var entry : rentedCameras) {
            var rental = entry.getValue();
            System.out.printf("%-10s| %-11s| %-18s| %s%n",
                    entry.getKey(),
                    rental.getClientId(),
                    rental.getStartDate(),
                    rental.getDueDate());
        }
    }

    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número válido.");
            }
        }
    }
}