
package service;

import controller.RentalManager;
import model.Camera;
import java.util.List;
import java.util.Map;

public class PhotoRentalServiceImpl implements PhotoRentalService {
    private final RentalManager rentalManager;

    public PhotoRentalServiceImpl() {
        this.rentalManager = new RentalManager();
    }

    @Override
    public List<Camera> getAvailableCameras() {
        return rentalManager.getAvailableCameras();
    }

    @Override
    public boolean rentCamera(String cameraId, String clientId) {
        return rentalManager.rentCamera(cameraId, clientId);
    }

    @Override
    public boolean returnCamera(String cameraId) {
        return rentalManager.returnCamera(cameraId);
    }

    @Override
    public List<Map.Entry<String, model.Rental>> getRentedCameras() {
        return rentalManager.getRentedCameras();
    }

    @Override
    public boolean isClientPenalized(String clientId) {
        return rentalManager.isClientPenalized(clientId);
    }
}
