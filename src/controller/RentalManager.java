package controller;

import model.Camera;
import model.Rental;
import java.time.LocalDate;
import java.util.*;

/**
 * Clase que gestiona todas las operaciones de alquiler del sistema FotoExpres.
 * Se encarga de manejar el inventario de cámaras, los alquileres activos
 * y el registro de clientes penalizados.
 */
public class RentalManager {
    private List<Camera> cameras;
    private Map<String, Rental> activeRentals;
    private Map<String, LocalDate> penalizedClients;

    /**
     * Constructor que inicializa las estructuras de datos necesarias.
     */
    public RentalManager() {
        this.cameras = new ArrayList<>();
        this.activeRentals = new HashMap<>();
        this.penalizedClients = new HashMap<>();
        initializeSampleData();
    }

    /**
     * Inicializa datos de ejemplo para pruebas.
     */
    private void initializeSampleData() {
        // Agregar algunas cámaras de ejemplo
        cameras.add(new model.DSLRCamera("CAM001", "Canon", "EOS 2000D", 25.99, 6400, true, "EF-S"));
        cameras.add(new model.DSLRCamera("CAM002", "Nikon", "D3500", 27.50, 25600, true, "F"));
        cameras.add(new model.DSLRCamera("CAM003", "Sony", "Alpha A7 III", 45.75, 204800, true, "E"));
    }

    /**
     * Registra un nuevo alquiler de cámara.
     * @param cameraId ID de la cámara a alquilar
     * @param clientId ID del cliente que realiza el alquiler
     * @return true si el alquiler fue exitoso, false en caso contrario
     */
    public boolean rentCamera(String cameraId, String clientId) {
        // Verificar si el cliente está penalizado
        if (isClientPenalized(clientId)) {
            System.out.println("El cliente está actualmente penalizado y no puede alquilar.");
            return false;
        }

        // Verificar si el cliente ya tiene un alquiler activo
        if (activeRentals.values().stream().anyMatch(r -> r.getClientId().equals(clientId))) {
            System.out.println("El cliente ya tiene un alquiler activo. Solo se permite un alquiler por cliente.");
            return false;
        }

        // Buscar la cámara por ID
        Optional<Camera> cameraOpt = cameras.stream()
                .filter(c -> c.getId().equals(cameraId) && !c.isRented())
                .findFirst();

        if (cameraOpt.isPresent()) {
            Camera camera = cameraOpt.get();
            if (camera.rent(clientId)) {
                Rental rental = new Rental(cameraId, clientId, LocalDate.now());
                activeRentals.put(cameraId, rental);
                System.out.println("Alquiler registrado exitosamente: " + camera);
                return true;
            }
        }

        System.out.println("No se pudo realizar el alquiler. La cámara no está disponible o no existe.");
        return false;
    }

    /**
     * Registra la devolución de una cámara alquilada.
     * @param cameraId ID de la cámara a devolver
     * @return true si la devolución fue exitosa, false en caso contrario
     */
    public boolean returnCamera(String cameraId) {
        Rental rental = activeRentals.get(cameraId);
        if (rental != null) {
            // Actualizar el estado de la cámara
            cameras.stream()
                .filter(c -> c.getId().equals(cameraId))
                .findFirst()
                .ifPresent(Camera::returnCamera);

            // Registrar la devolución
            boolean isLate = rental.returnCamera(LocalDate.now());

            // Aplicar penalización si corresponde
            if (isLate) {
                LocalDate penaltyEndDate = LocalDate.now().plusDays(Rental.PENALTY_DAYS);
                penalizedClients.put(rental.getClientId(), penaltyEndDate);
                System.out.println("¡Atención! El cliente ha sido penalizado hasta " + penaltyEndDate);
            }

            // Calcular costo total
            double dailyRate = cameras.stream()
                .filter(c -> c.getId().equals(cameraId))
                .findFirst()
                .map(Camera::getRentalPricePerDay)
                .orElse(0.0);

            // Mostrar resumen
            System.out.println("Devolución registrada exitosamente:");
            System.out.println(rental);
            System.out.printf("Costo total: $%.2f\n", rental.calculateTotalCost(dailyRate));

            // Eliminar de alquileres activos
            activeRentals.remove(cameraId);
            return true;
        }

        System.out.println("No se encontró un alquiler activo para la cámara especificada.");
        return false;
    }

    /**
     * Verifica si un cliente está actualmente penalizado.
     * @param clientId ID del cliente a verificar
     * @return true si el cliente está penalizado, false en caso contrario
     */
    public boolean isClientPenalized(String clientId) {
        if (penalizedClients.containsKey(clientId)) {
            LocalDate penaltyEndDate = penalizedClients.get(clientId);
            if (LocalDate.now().isBefore(penaltyEndDate)) {
                return true;
            } else {
                // Eliminar la penalización si ya expiró
                penalizedClients.remove(clientId);
            }
        }
        return false;
    }

    /**
     * Obtiene una lista de todas las cámaras disponibles para alquilar.
     * @return Lista de cámaras disponibles
     */
    public List<Camera> getAvailableCameras() {
        List<Camera> availableCameras = new ArrayList<>();
        for (Camera camera : cameras) {
            if (!camera.isRented()) {
                availableCameras.add(camera);
            }
        }
        return availableCameras;
    }

    /**
     * Obtiene una lista de todas las cámaras alquiladas actualmente.
     * @return Lista de cámaras alquiladas
     */
    public List<Map.Entry<String, Rental>> getRentedCameras() {
        return new ArrayList<>(activeRentals.entrySet());
    }
}
