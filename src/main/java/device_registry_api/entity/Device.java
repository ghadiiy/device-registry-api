package device_registry_api.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "devices")
public class Device {
    @Id
    @Column(name = "device_id", length = 15)
    @NotBlank(message = "Device ID cannot be blank")
    private String deviceId;


    @Column(name = "device_name", nullable = false,length = 75)
    @NotBlank(message = "Device name cannot be blank")
    private String deviceName;

   @Enumerated(EnumType.STRING)
    @Column(name = "device_type", nullable = false)
    private DeviceType deviceType;

    public DeviceType getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(DeviceType deviceType) {
        this.deviceType = deviceType;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public Device() {

    }

}

