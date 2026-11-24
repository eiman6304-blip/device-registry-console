package org.example;

import java.util.ArrayList;
import java.util.List;

public class InMemoryDeviceRepository implements DeviceRepository {

    private final List<device> devices = new ArrayList<>();
    @Override
    public void save(device device) {
        devices.add(device);
    }
    @Override
    public List<device> findAll() {
        return new ArrayList<>(devices);
    }
    @Override
    public device findById(String id) {
        for (device d : devices) {
            if (d.getId().equalsIgnoreCase(id)) {
                return d;
            }
        }
        return null;
    }
}