package com.parking;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CarParkingApp {
    private static final int TOTAL_SLOTS = 10;
    private static final double CAR_RATE_PER_HOUR = 40.00;
    private static final double BIKE_RATE_PER_HOUR = 20.00;

    private static List<ParkingSlot> slots = new ArrayList<>();
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void main(String[] args) {
        initializeSlots();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("=== Car Parking Management System ===");
            System.out.println("1. Park a Vehicle");
            System.out.println("2. Remove a Vehicle (Exit & Bill)");
            System.out.println("3. View Parking Slots Status");
            System.out.println("4. Search Vehicle by Plate Number");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            switch (choice) {
                case 1 -> parkVehicle(scanner);
                case 2 -> removeVehicle(scanner);
                case 3 -> viewSlots();
                case 4 -> searchVehicle(scanner);
                case 5 -> System.out.println("Exiting Car Parking Management System.");
                default -> System.out.println("Invalid choice. Try again.\n");
            }
        } while (choice != 5);

        scanner.close();
    }

    private static void initializeSlots() {
        for (int i = 1; i <= TOTAL_SLOTS; i++) {
            slots.add(new ParkingSlot(i));
        }
    }

    private static void parkVehicle(Scanner scanner) {
        ParkingSlot freeSlot = null;
        for (ParkingSlot slot : slots) {
            if (!slot.isOccupied()) {
                freeSlot = slot;
                break;
            }
        }

        if (freeSlot == null) {
            System.out.println("Sorry! Parking lot is currently full.\n");
            return;
        }

        System.out.print("Enter Vehicle License Plate (e.g., TS09AB1234): ");
        String plate = scanner.nextLine().trim().toUpperCase();

        // Check if already parked
        for (ParkingSlot slot : slots) {
            if (slot.isOccupied() && slot.getVehicle().getLicensePlate().equals(plate)) {
                System.out.println("Vehicle " + plate + " is already parked in Slot " + slot.getSlotNumber() + ".\n");
                return;
            }
        }

        System.out.print("Enter Vehicle Type (CAR / BIKE): ");
        String type = scanner.nextLine().trim().toUpperCase();
        if (!type.equals("CAR") && !type.equals("BIKE")) {
            System.out.println("Invalid type. Defaulting to CAR.");
            type = "CAR";
        }

        System.out.print("Enter Owner Name: ");
        String owner = scanner.nextLine().trim();

        Vehicle vehicle = new Vehicle(plate, type, owner);
        freeSlot.park(vehicle);

        System.out.println("\nVehicle parked successfully!");
        System.out.println("Assigned Slot : " + freeSlot.getSlotNumber());
        System.out.println("Entry Time    : " + vehicle.getEntryTime().format(FORMATTER) + "\n");
    }

    private static void removeVehicle(Scanner scanner) {
        System.out.print("Enter License Plate to exit: ");
        String plate = scanner.nextLine().trim().toUpperCase();

        for (ParkingSlot slot : slots) {
            if (slot.isOccupied() && slot.getVehicle().getLicensePlate().equals(plate)) {
                Vehicle v = slot.removeVehicle();
                LocalDateTime exitTime = LocalDateTime.now();

                long minutes = Duration.between(v.getEntryTime(), exitTime).toMinutes();
                long billedHours = Math.max(1, (long) Math.ceil(minutes / 60.0));
                double rate = v.getVehicleType().equals("BIKE") ? BIKE_RATE_PER_HOUR : CAR_RATE_PER_HOUR;
                double totalFee = billedHours * rate;

                printReceipt(slot.getSlotNumber(), v, exitTime, billedHours, rate, totalFee);
                return;
            }
        }
        System.out.println("Vehicle with plate " + plate + " not found.\n");
    }

    private static void printReceipt(int slotNo, Vehicle v, LocalDateTime exitTime, long hours, double rate, double total) {
        System.out.println("\n==========================================");
        System.out.println("             PARKING RECEIPT              ");
        System.out.println("==========================================");
        System.out.printf("Slot Number    : %d%n", slotNo);
        System.out.printf("Vehicle Plate  : %s%n", v.getLicensePlate());
        System.out.printf("Vehicle Type   : %s%n", v.getVehicleType());
        System.out.printf("Owner Name     : %s%n", v.getOwnerName());
        System.out.println("------------------------------------------");
        System.out.printf("Entry Time     : %s%n", v.getEntryTime().format(FORMATTER));
        System.out.printf("Exit Time      : %s%n", exitTime.format(FORMATTER));
        System.out.printf("Billed Hours   : %d hr(s)%n", hours);
        System.out.printf("Hourly Rate    : %.2f%n", rate);
        System.out.println("------------------------------------------");
        System.out.printf("TOTAL FEE      : %.2f%n", total);
        System.out.println("==========================================\n");
    }

    private static void viewSlots() {
        System.out.println("\n--- Parking Lot Status ---");
        for (ParkingSlot slot : slots) {
            System.out.println(slot);
        }
        System.out.println();
    }

    private static void searchVehicle(Scanner scanner) {
        System.out.print("Enter License Plate to search: ");
        String plate = scanner.nextLine().trim().toUpperCase();

        for (ParkingSlot slot : slots) {
            if (slot.isOccupied() && slot.getVehicle().getLicensePlate().equals(plate)) {
                System.out.println("\nFound: " + slot + "\n");
                return;
            }
        }
        System.out.println("Vehicle " + plate + " is not currently parked.\n");
    }
}