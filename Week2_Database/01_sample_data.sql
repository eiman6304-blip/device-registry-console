CREATE DATABASE device_registry;
USE device_registry;
CREATE TABLE devices (
    device_code VARCHAR(50) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    device_type VARCHAR(20) NOT NULL
);
DESCRIBE devices;
CREATE TABLE device_events (
    event_id INT AUTO_INCREMENT PRIMARY KEY,
    device_code VARCHAR(50) NOT NULL,
    event_type VARCHAR(50) NOT NULL,
    event_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (device_code) REFERENCES devices(device_code)
);


SELECT * FROM device_events;