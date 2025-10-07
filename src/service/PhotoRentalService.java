
package service;

import model.Camera;
import java.util.List;
import java.util.Map;

public interface PhotoRentalService {
    List<Camera> getAvailableCameras();
    boolean rentCamera(String cameraId, String clientId);
    boolean returnCamera(String cameraId);
    List<Map.Entry<String, model.Rental>> getRentedCameras();
    boolean isClientPenalized(String clientId);
}