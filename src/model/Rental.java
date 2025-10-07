package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Clase que gestiona el alquiler de una cámara por parte de un cliente.
 * Controla las fechas de alquiler, devolución y calcula penalizaciones si es necesario.
 */
public class Rental {
    public static final int MAX_RENTAL_DAYS = 8;
    public static final int PENALTY_DAYS = 90; // 3 meses de penalización en días

    private String cameraId;
    private String clientId;
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private boolean isPenalized;

    /**
     * Constructor para crear un nuevo alquiler
     * @param cameraId ID de la cámara alquilada
     * @param clientId ID del cliente que alquila
     * @param startDate Fecha de inicio del alquiler
     */
    public Rental(String cameraId, String clientId, LocalDate startDate) {
        this.cameraId = cameraId;
        this.clientId = clientId;
        this.startDate = startDate;
        this.dueDate = startDate.plusDays(MAX_RENTAL_DAYS);
        this.returnDate = null;
        this.isPenalized = false;
    }

    /**
     * Registra la devolución de la cámara y calcula si hay penalización
     * @param returnDate Fecha de devolución
     * @return true si se aplicó una penalización, false en caso contrario
     */
    public boolean returnCamera(LocalDate returnDate) {
        this.returnDate = returnDate;

        // Verificar si hay penalización
        if (returnDate.isAfter(dueDate)) {
            this.isPenalized = true;
            return true;
        }
        return false;
    }

    // Getters
    public String getCameraId() { return cameraId; }
    public String getClientId() { return clientId; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public boolean isPenalized() { return isPenalized; }
    public int getPenaltyDays() { return isPenalized ? PENALTY_DAYS : 0; }

    /**
     * Calcula el número de días de alquiler
     * @return Número de días entre la fecha de inicio y la de devolución
     */
    public long getRentalDays() {
        if (returnDate == null) {
            return ChronoUnit.DAYS.between(startDate, LocalDate.now());
        }
        return ChronoUnit.DAYS.between(startDate, returnDate);
    }

    /**
     * Calcula el costo total del alquiler
     * @param dailyRate Precio por día de alquiler
     * @return Costo total del alquiler
     */
    public double calculateTotalCost(double dailyRate) {
        return getRentalDays() * dailyRate;
    }

    @Override
    public String toString() {
        return String.format("Alquiler - Cámara: %s, Cliente: %s\n" +
                           "Período: %s a %s\n" +
                           "Estado: %s%s",
                cameraId, clientId,
                startDate,
                returnDate != null ? returnDate.toString() : "Pendiente",
                isPenalized ? "PENALIZADO (" + PENALTY_DAYS + " días)" : "Normal",
                returnDate != null ?
                    String.format("\nDías de alquiler: %d", getRentalDays()) : "");
    }
}
