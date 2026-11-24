package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DeviceServiceTest {
    private final DeviceRepository repository = new InMemoryDeviceRepository();
    private final DeviceService service = new DeviceService(repository);
    @Test
    void shouldRegisterValidDevice() {

        service.registerDevice("101", "Main Gate", "RFID");

        device savedDevice = repository.findById("101");

        assertNotNull(savedDevice);
    }
    @Test
    void shouldRejectBlankName() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.registerDevice("102", "", "RFID");
        });
    }
    @Test
    void shouldRejectUnsupportedType() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.registerDevice("103", "Office Laptop", "LAPTOP");
        });
    }
    @Test
    void shouldRejectDuplicateId() {
        service.registerDevice("104", "Main Gate", "RFID");
        assertThrows(IllegalArgumentException.class, () -> {
            service.registerDevice("104", "Second Gate", "CAMERA");
        });
        assertEquals(1, repository.findAll().size());
    }
}