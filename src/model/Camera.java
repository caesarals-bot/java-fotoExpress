package model;

/**
 * Clase base que representa una cámara genérica en el sistema FotoExpres.
 * Contiene los atributos y métodos comunes a todos los tipos de cámaras.
 */
public class Camera {
    protected String id;
    protected String brand;
    protected String model;
    protected double rentalPricePerDay;
    protected boolean isRented;
    protected String rentedTo;

    /**
     * Constructor de la clase Camera
     * @param id Identificador único de la cámara
     * @param brand Marca de la cámara
     * @param model Modelo de la cámara
     * @param rentalPricePerDay Precio de alquiler por día
     */
    public Camera(String id, String brand, String model, double rentalPricePerDay) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.rentalPricePerDay = rentalPricePerDay;
        this.isRented = false;
        this.rentedTo = null;
    }

    // Getters y setters básicos
    public String getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getRentalPricePerDay() { return rentalPricePerDay; }
    public boolean isRented() { return isRented; }
    public String getRentedTo() { return rentedTo; }

    /**
     * Método para alquilar la cámara
     * @param clientId ID del cliente que alquila la cámara
     * @return true si el alquiler fue exitoso, false si la cámara ya está alquilada
     */
    public boolean rent(String clientId) {
        if (!isRented) {
            this.isRented = true;
            this.rentedTo = clientId;
            return true;
        }
        return false;
    }

    /**
     * Método para devolver la cámara
     * @return true si la devolución fue exitosa, false si la cámara no estaba alquilada
     */
    public boolean returnCamera() {
        if (isRented) {
            this.isRented = false;
            this.rentedTo = null;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("Cámara %s %s (ID: %s) - %s - Precio/día: $%.2f",
                brand, model, id,
                isRented ? "Alquilada a: " + rentedTo : "Disponible",
                rentalPricePerDay);
    }
}
