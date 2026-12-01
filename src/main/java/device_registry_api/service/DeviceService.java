package device_registry_api.service;
import device_registry_api.entity.Device;
import device_registry_api.repository.DeviceRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import device_registry_api.dto.DeviceRequest;
import device_registry_api.dto.DeviceResponse;
import java.util.ArrayList;
import device_registry_api.exception.ResourceNotFoundException;

@Service

public class DeviceService {
    private final DeviceRepository deviceRepository;

    public DeviceService(DeviceRepository deviceRepository){
        this.deviceRepository=deviceRepository;
    }
    public DeviceResponse addDevice(DeviceRequest request) {
        if (deviceRepository.existsById(request.getDeviceId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Device ID already exists"
            );
        }

        Device device = new Device();
        device.setDeviceId(request.getDeviceId());
        device.setDeviceName(request.getDeviceName());
        device.setDeviceType(request.getDeviceType());

        Device savedDevice = deviceRepository.save(device);

        DeviceResponse response = new DeviceResponse();
        response.setDeviceId(savedDevice.getDeviceId());
        response.setDeviceName(savedDevice.getDeviceName());
        response.setDeviceType(savedDevice.getDeviceType());

        return response;
    }
    public List<DeviceResponse> getAllDevices() {
        List<Device> devices = deviceRepository.findAll();
        List<DeviceResponse> responses = new ArrayList<>();

        for (Device device : devices) {
            DeviceResponse response = new DeviceResponse();
            response.setDeviceId(device.getDeviceId());
            response.setDeviceName(device.getDeviceName());
            response.setDeviceType(device.getDeviceType());
            responses.add(response);
        }

        return responses;
    }
   public DeviceResponse getDeviceById(String id){
        Device device=deviceRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("DEVICE NOT FOUND WITH ID:"+id));
  DeviceResponse response=new DeviceResponse();
  response.setDeviceId(device.getDeviceId());
  response.setDeviceName(device.getDeviceName());
  response.setDeviceType(device.getDeviceType());
  return response;
   }
}
