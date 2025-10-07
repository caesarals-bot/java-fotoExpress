package model;

/**
 * Clase que representa una cámara DSLR en el sistema FotoExpres.
 * Hereda de la clase base Camera y añade características específicas de cámaras DSLR.
 */
public class DSLRCamera extends Camera {
    private int maxISO;
    private boolean hasVideo;
    private String lensMount;

    /**
     * Constructor de la clase DSLRCamera
     * @param id Identificador único de la cámara
     * @param brand Marca de la cámara
     * @param model Modelo de la cámara
     * @param rentalPricePerDay Precio de alquiler por día
     * @param maxISO Sensibilidad ISO máxima
     * @param hasVideo Indica si la cámara tiene capacidad de video
     * @param lensMount Tipo de montura de lente
     */
    public DSLRCamera(String id, String brand, String model, double rentalPricePerDay,
                     int maxISO, boolean hasVideo, String lensMount) {
        super(id, brand, model, rentalPricePerDay);
        this.maxISO = maxISO;
        this.hasVideo = hasVideo;
        this.lensMount = lensMount;
    }

    // Getters específicos para DSLR
    public int getMaxISO() { return maxISO; }
    public boolean hasVideo() { return hasVideo; }
    public String getLensMount() { return lensMount; }

    @Override
    public String toString() {
        return String.format("%s\nTipo: DSLR - ISO Máx: %d - Video: %s - Montura: %s",
                super.toString(),
                maxISO,
                hasVideo ? "Sí" : "No",
                lensMount);
    }
}
