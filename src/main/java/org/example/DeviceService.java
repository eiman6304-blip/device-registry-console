package org.example;

public class DeviceService {
    private final DeviceRepository repository;

    public DeviceService(DeviceRepository repository) {
        this.repository = repository;
    }

    public void registerDevice(String id, String name, String type) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Device ID cannot be blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Device name cannot be blank");
        }
        if (repository.findById(id) != null) {
            throw new IllegalArgumentException("Device ID already exists");
        }
        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("Device type cannot be blank");
        }
        DeviceType deviceType;

        try {
            deviceType = DeviceType.valueOf(type.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Unsupported device type");
        }
        device newDevice = new device(id, name, deviceType);
        repository.save(newDevice);
    }




}
