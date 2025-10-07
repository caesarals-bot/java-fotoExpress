

import service.PhotoRentalService;
import service.PhotoRentalServiceImpl;
import ui.ConsoleUI;

public class MainApp {
    public static void main(String[] args) {
        // Inicializar servicios
        PhotoRentalService rentalService = new PhotoRentalServiceImpl();

        // Iniciar la interfaz de usuario
        ConsoleUI ui = new ConsoleUI(rentalService);
        ui.start();
    }
}