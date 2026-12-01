package device_registry_api.service;

import device_registry_api.dto.DeviceRequest;
import device_registry_api.dto.DeviceResponse;
import device_registry_api.entity.DeviceType;
import device_registry_api.repository.DeviceRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.junit.jupiter.api.BeforeEach;
import device_registry_api.repository.DeviceRepository;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class DeviceServiceTest {

    @Autowired
    private DeviceService deviceService;

    @Autowired
    private DeviceRepository deviceRepository;

    @BeforeEach
    void cleanDatabase() {
        deviceRepository.deleteAll();
    }
    @Test
    void shouldAddDeviceSuccessfully() {
        DeviceRequest request = new DeviceRequest();
        request.setDeviceId("TEST-001");
        request.setDeviceName("Test Camera");
        request.setDeviceType(DeviceType.CAMERA);

        DeviceResponse response = deviceService.addDevice(request);

        assertEquals("TEST-001", response.getDeviceId());
        assertEquals("Test Camera", response.getDeviceName());
        assertEquals(DeviceType.CAMERA, response.getDeviceType());
    }
}