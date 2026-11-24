USE device_registry;

INSERT INTO devices (device_code, name, device_type)
VALUES
('RFID-001', 'Main Gate Reader', 'RFID'),
('IO-001', 'Gate IO Controller', 'IO'),
('CAM-001', 'Entry Camera', 'CAMERA');


INSERT INTO device_events (device_code, event_type)
VALUES
('RFID-001', 'ACCESS_GRANTED'),
('RFID-001', 'ACCESS_DENIED'),
('IO-001', 'STATUS_CHANGED');
SELECT * FROM devices;
SELECT * FROM device_events;