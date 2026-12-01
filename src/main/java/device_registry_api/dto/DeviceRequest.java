package device_registry_api.dto;
import device_registry_api.entity.DeviceType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public class DeviceRequest {
    private String deviceId;
    private String deviceName;
    private DeviceType deviceType;

    @NotBlank(message = "ID CANNOT BE BLANK")
    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    @NotBlank(message = "NAME CANNOT BE BLANK")
    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    @NotNull(message = "TYPE CANNOT BE BLANK")
    public DeviceType getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(DeviceType deviceType) {
        this.deviceType = deviceType;
    }
}
