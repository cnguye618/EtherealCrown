package com.etherealcrown.booking;

import com.etherealcrown.booking.model.Appointment;
import com.etherealcrown.booking.model.Client;
import com.etherealcrown.booking.model.Service;
import com.etherealcrown.booking.service.SalonService;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class HairstylistBookingApp {
    private static final DateTimeFormatter INPUT_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        SalonService salonService = new SalonService();
        boolean running = true;

        printWelcome();

        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    registerClient(salonService);
                    break;
                case 2:
                    displayServices(salonService);
                    break;
                case 3:
                    bookAppointment(salonService);
                    break;
                case 4:
                    displayClientAppointments(salonService);
                    break;
                case 5:
                    displayOwnerSchedule(salonService);
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Please enter a valid option.");
                    break;
            }
        }
    }

    private static void printWelcome() {
        System.out.println("============================================");
        System.out.println(" Ethereal Crown Booking System");
        System.out.println("============================================");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1. Register a new client");
        System.out.println("2. View services");
        System.out.println("3. Book an appointment");
        System.out.println("4. View appointments for a client");
        System.out.println("5. View Camille's schedule");
        System.out.println("0. Exit");
    }

    private static void registerClient(SalonService salonService) {
        System.out.println();
        System.out.println("Register New Client");
        System.out.println("-------------------");

        String firstName = readLine("First name: ");
        String lastName = readLine("Last name: ");
        String phoneNumber = readLine("Phone number: ");
        String emailAddress = readLine("Email address: ");

        Client client = salonService.registerClient(firstName, lastName, phoneNumber, emailAddress);
        System.out.println("Client created: " + client);
    }

    private static void displayServices(SalonService salonService) {
        System.out.println();
        System.out.println("Available Services");
        System.out.println("------------------");

        for (Service service : salonService.getServices()) {
            System.out.println(service);
        }
    }

    private static void bookAppointment(SalonService salonService) {
        System.out.println();
        System.out.println("Book Appointment");
        System.out.println("----------------");

        List<Client> clients = salonService.getClients();
        if (clients.isEmpty()) {
            System.out.println("Please create a client before booking an appointment.");
            return;
        }

        System.out.println("Clients:");
        for (Client client : clients) {
            System.out.println(client);
        }

        System.out.println();
        System.out.println("Services:");
        for (Service service : salonService.getServices()) {
            System.out.println(service);
        }

        String clientId = readLine("Enter client ID: ");
        String serviceId = readLine("Enter service ID: ");
        String dateTimeInput = readLine("Enter date/time (yyyy-MM-dd HH:mm): ");

        try {
            LocalDateTime appointmentDateTime = LocalDateTime.parse(dateTimeInput, INPUT_FORMATTER);
            Appointment appointment = salonService.bookAppointment(clientId, serviceId, appointmentDateTime);
            System.out.println("Appointment booked: " + appointment);
        } catch (DateTimeParseException exception) {
            System.out.println("Invalid date/time format. Use yyyy-MM-dd HH:mm.");
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private static void displayClientAppointments(SalonService salonService) {
        System.out.println();
        System.out.println("Client Appointments");
        System.out.println("-------------------");

        for (Client client : salonService.getClients()) {
            System.out.println(client);
        }

        String clientId = readLine("Enter client ID: ");

        try {
            List<Appointment> appointments = salonService.getAppointmentsForClient(clientId);
            if (appointments.isEmpty()) {
                System.out.println("No appointments found.");
                return;
            }

            for (Appointment appointment : appointments) {
                System.out.println(appointment);
            }
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private static void displayOwnerSchedule(SalonService salonService) {
        System.out.println();
        System.out.println("Camille's Schedule");
        System.out.println("------------------");

        try {
            List<Appointment> appointments = salonService.getAppointmentsForHairstylist(
                salonService.getOwnerStylist().getUserId()
            );
            if (appointments.isEmpty()) {
                System.out.println("No appointments found.");
                return;
            }

            for (Appointment appointment : appointments) {
                System.out.println(appointment);
            }
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            String input = readLine(prompt);
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }
}
