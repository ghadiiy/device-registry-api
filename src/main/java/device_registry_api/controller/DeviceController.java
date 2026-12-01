package device_registry_api.controller;
import device_registry_api.service.DeviceService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import device_registry_api.dto.DeviceRequest;
import device_registry_api.dto.DeviceResponse;


@RestController
@RequestMapping("/api/devices")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;

    }
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public DeviceResponse addDevice(@Valid @RequestBody DeviceRequest request) {
        return deviceService.addDevice(request);
    }
    @GetMapping
    public List<DeviceResponse> getAllDevices() {
        return deviceService.getAllDevices();
    }
    @GetMapping("/{id}")
    public DeviceResponse getDeviceById(@PathVariable String id) {
        return deviceService.getDeviceById(id);
    }

}
