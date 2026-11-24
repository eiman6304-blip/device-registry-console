# Device Registry Console

## 1. Project Description

A Java console application for managing devices.

The application allows users to:
- Add new devices.
- Display all registered devices.
- Search for a device by ID.
- Exit the application.

## 2. Device Types

The supported device types are:
- RFID
- IO
- CAMERA

## 3. Requirements

- JDK 21
- Apache Maven
- Java IDE
- MySQL Server
- MySQL Workbench

## 4. Run the Application

Open `Main.java` in IntelliJ IDEA and run the main method.

## 5. Validation

The application checks:
- Empty device IDs, names, and types.
- Duplicate device IDs (case-insensitive).
- Unsupported device types.
- Invalid menu input.

## 6. Data Storage and Application Structure

The application uses a layered structure:

- `device`: Represents device information.
- `DeviceType`: Defines supported device types.
- `DeviceRepository`: Defines data access operations.
- `InMemoryDeviceRepository`: Stores devices in memory using an ArrayList.
- `DeviceService`: Handles registration and validation rules.
- `Main`: Handles user input and output.

The repository is injected into `DeviceService` through its constructor.

The current Java application uses in-memory storage. MySQL database integration is documented separately and is planned for the next development stage.

## 7. Unit Testing

JUnit 5 is used to test the business rules in `DeviceService`.

Test cases include:
1. Registering a valid device.
2. Rejecting a blank device name.
3. Rejecting an unsupported device type.
4. Rejecting duplicate device IDs.

**Test Result:** All tests passed successfully using Maven (`mvn test`).

## 8. Database Design

The MySQL database is named `device_registry`.

It contains two tables:

### Devices

- `device_code`: Primary Key.
- `name`: Device name.
- `device_type`: Device type.

### Device Events

- `event_id`: Auto-increment Primary Key.
- `device_code`: Foreign Key referencing `devices`.
- `event_type`: Event description.
- `event_timestamp`: Event creation timestamp.

### Relationship

One device can have multiple events, while each event belongs to one device (One-to-Many).

The ER diagram is available in `Week2_Database/device_registry_er_diagram.png`.

## 9. Database Design Decisions

1. **Primary Key:** `device_code` uniquely identifies each device and prevents duplicate device codes.

2. **Foreign Key:** `device_code` in `device_events` ensures that every event belongs to an existing device.

## 10. SQL Queries and Verification

Four queries were implemented and tested:

1. Display all devices.
2. Display recent events with device names, ordered newest to oldest.
3. Count events per device, including devices with zero events.
4. Search events within a specified time range.

### Expected Sample Event Counts

| Device | Event Count |
|---|---:|
| RFID-001 | 2 |
| IO-001 | 1 |
| CAM-001 | 0 |

### Constraint Verification

- Duplicate device codes were rejected by the primary key constraint.
- Events referencing nonexistent devices were rejected by the foreign key constraint.

## 11. Transaction Testing

### COMMIT

Inserted a test device (`TEST-COMMIT-001`) and its first event within one transaction.

**Result:** Both records were saved successfully.

### ROLLBACK

Inserted another test device (`TEST-ROLLBACK-001`) and its first event within a transaction, then rolled back.

**Result:** Neither record remained in the database.
12. Peer Review

**Peer Schema Reviewed:** Layan

**Suggested Improvement:**

The `devices` table in Layan's database schema is missing a `device_type` column. I recommended adding this column to store the type of each device (RFID, IO, or CAMERA). This would make device classification and identification easier.the actual review.]
## 13. Working Hours

**Actual Time Spent:** 10 hours

## 14. Database Files

The `Week2_Database` folder contains:

- `01_create_schema.sql`
- `02_sample_data.sql`
- `device_registry_er_diagram.png`
