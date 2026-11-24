
package org.example;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;
/**
 * Runs the Device Registry Console application.
 */
public class Main {

    /**
     * Starts the application and handles user menu choices.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        DeviceRepository repository = new InMemoryDeviceRepository();

        DeviceService service = new DeviceService(repository);


        while (true) {

            System.out.println("\n===== Device Registry =====");
            System.out.println("1. Add Device");
            System.out.println("2. List Devices");
            System.out.println("3. Search Device");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choiceInput = scanner.nextLine().trim();

            int choice;

            try {
                choice = Integer.parseInt(choiceInput);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number from 1 to 4.");
                continue;
            }

            switch (choice) {

                case 1: {
                    System.out.print("Enter Device ID: ");
                    String id = scanner.nextLine().trim();


                    System.out.print("Enter Device Name: ");
                    String name = scanner.nextLine().trim();



                    System.out.print("Enter Device Type (RFID, IO, CAMERA): ");
                    String typeInput = scanner.nextLine().trim();

                    try {
                        service.registerDevice(id, name, typeInput);
                        System.out.println("Device added successfully!");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }


                }

                case 2: {
                    List<device> allDevices = repository.findAll();
                    if (allDevices.isEmpty() ){
                        System.out.println("No devices found.");
                    } else {
                        for (int i = 0; i < allDevices.size(); i++) {
                            System.out.println("ID: " + allDevices.get(i).getId());
                            System.out.println("Name: " + allDevices.get(i).getName());
                            System.out.println("Type: " + allDevices.get(i).getType());
                            System.out.println("-------------------");
                        }
                    }

                    break;
                }

                case 3: {
                    System.out.print("Enter Device ID to search: ");
                    String searchId = scanner.nextLine().trim();

                    if (searchId.isEmpty()) {
                        System.out.println("Device ID cannot be empty.");
                        break;
                    }
                    device foundDevice = repository.findById(searchId);
                    if (foundDevice != null) {
                        System.out.println("Device found!");
                        System.out.println("ID: " + foundDevice.getId());
                        System.out.println("Name: " + foundDevice.getName());
                        System.out.println("Type: " + foundDevice.getType());
                    } else {
                        System.out.println("Device not found.");
                    }
                    break;
                }

                case 4: {
                    System.out.println("Exit selected");
                    scanner.close();
                    return;
                }

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
