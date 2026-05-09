package com.etherealcrown.booking.service;

import com.etherealcrown.booking.model.Appointment;
import com.etherealcrown.booking.model.AppointmentStatus;
import com.etherealcrown.booking.model.Client;
import com.etherealcrown.booking.model.Hairstylist;
import com.etherealcrown.booking.model.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SalonService {
    private final List<Client> clients;
    private final List<Hairstylist> hairstylists;
    private final List<Service> services;
    private final List<Appointment> appointments;

    private int clientCounter;
    private int hairstylistCounter;
    private int serviceCounter;
    private int appointmentCounter;

    public SalonService() {
        this.clients = new ArrayList<Client>();
        this.hairstylists = new ArrayList<Hairstylist>();
        this.services = new ArrayList<Service>();
        this.appointments = new ArrayList<Appointment>();

        this.clientCounter = 1;
        this.hairstylistCounter = 1;
        this.serviceCounter = 1;
        this.appointmentCounter = 1;

        seedData();
    }

    public List<Client> getClients() {
        return Collections.unmodifiableList(clients);
    }

    public List<Hairstylist> getHairstylists() {
        return Collections.unmodifiableList(hairstylists);
    }

    public Hairstylist getOwnerStylist() {
        if (hairstylists.isEmpty()) {
            throw new IllegalStateException("No stylist has been configured.");
        }
        return hairstylists.get(0);
    }

    public List<Service> getServices() {
        return Collections.unmodifiableList(services);
    }

    public List<Appointment> getAllAppointments() {
        List<Appointment> result = new ArrayList<Appointment>(appointments);
        sortAppointments(result);
        return result;
    }

    public Client registerClient(String firstName, String lastName, String phoneNumber, String emailAddress) {
        Client client = new Client(nextClientId(), firstName, lastName, phoneNumber, emailAddress);
        clients.add(client);
        return client;
    }

    public int removeClient(String clientId) {
        Client client = findClientById(clientId);
        if (client == null) {
            throw new IllegalArgumentException("Client ID not found.");
        }

        List<Appointment> appointmentsToRemove = new ArrayList<Appointment>(client.getAppointments());
        for (Appointment appointment : appointmentsToRemove) {
            removeAppointment(appointment);
        }

        clients.remove(client);
        return appointmentsToRemove.size();
    }

    public Appointment bookAppointment(String clientId, String hairstylistId, String serviceId, LocalDateTime appointmentDateTime) {
        Client client = findClientById(clientId);
        Hairstylist hairstylist = findHairstylistById(hairstylistId);
        Service service = findServiceById(serviceId);

        if (client == null) {
            throw new IllegalArgumentException("Client ID not found.");
        }
        if (hairstylist == null) {
            throw new IllegalArgumentException("Hairstylist ID not found.");
        }
        if (service == null) {
            throw new IllegalArgumentException("Service ID not found.");
        }
        if (!isStylistAvailable(hairstylistId, appointmentDateTime)) {
            throw new IllegalArgumentException("That hairstylist already has an appointment at that time.");
        }

        Appointment appointment = new Appointment(
            nextAppointmentId(),
            client,
            hairstylist,
            service,
            appointmentDateTime,
            AppointmentStatus.CONFIRMED
        );

        appointments.add(appointment);
        client.addAppointment(appointment);
        hairstylist.addAppointment(appointment);
        return appointment;
    }

    public Appointment bookAppointment(String clientId, String serviceId, LocalDateTime appointmentDateTime) {
        return bookAppointment(clientId, getOwnerStylist().getUserId(), serviceId, appointmentDateTime);
    }

    public List<Appointment> getAppointmentsForClient(String clientId) {
        Client client = findClientById(clientId);
        if (client == null) {
            throw new IllegalArgumentException("Client ID not found.");
        }

        List<Appointment> result = new ArrayList<Appointment>(client.getAppointments());
        sortAppointments(result);
        return result;
    }

    public List<Appointment> getAppointmentsForHairstylist(String hairstylistId) {
        Hairstylist hairstylist = findHairstylistById(hairstylistId);
        if (hairstylist == null) {
            throw new IllegalArgumentException("Hairstylist ID not found.");
        }

        List<Appointment> result = new ArrayList<Appointment>(hairstylist.getAppointments());
        sortAppointments(result);
        return result;
    }

    public void removeAppointment(String appointmentId) {
        Appointment appointment = findAppointmentById(appointmentId);
        if (appointment == null) {
            throw new IllegalArgumentException("Appointment ID not found.");
        }
        removeAppointment(appointment);
    }

    public boolean isStylistAvailable(String hairstylistId, LocalDateTime appointmentDateTime) {
        for (Appointment appointment : appointments) {
            if (
                appointment.getHairstylist().getUserId().equals(hairstylistId)
                    && appointment.getAppointmentDateTime().equals(appointmentDateTime)
                    && appointment.getStatus() != AppointmentStatus.CANCELLED
            ) {
                return false;
            }
        }
        return true;
    }

    private Client findClientById(String clientId) {
        for (Client client : clients) {
            if (client.getUserId().equalsIgnoreCase(clientId)) {
                return client;
            }
        }
        return null;
    }

    private Hairstylist findHairstylistById(String hairstylistId) {
        for (Hairstylist hairstylist : hairstylists) {
            if (hairstylist.getUserId().equalsIgnoreCase(hairstylistId)) {
                return hairstylist;
            }
        }
        return null;
    }

    private Service findServiceById(String serviceId) {
        for (Service service : services) {
            if (service.getServiceId().equalsIgnoreCase(serviceId)) {
                return service;
            }
        }
        return null;
    }

    private Appointment findAppointmentById(String appointmentId) {
        for (Appointment appointment : appointments) {
            if (appointment.getAppointmentId().equalsIgnoreCase(appointmentId)) {
                return appointment;
            }
        }
        return null;
    }

    private void removeAppointment(Appointment appointment) {
        appointments.remove(appointment);
        appointment.getClient().removeAppointment(appointment);
        appointment.getHairstylist().removeAppointment(appointment);
    }

    private void sortAppointments(List<Appointment> appointmentsToSort) {
        Collections.sort(
            appointmentsToSort,
            new Comparator<Appointment>() {
                @Override
                public int compare(Appointment first, Appointment second) {
                    return first.getAppointmentDateTime().compareTo(second.getAppointmentDateTime());
                }
            }
        );
    }

    private void seedData() {
        addService("Quick Weave", 180, 125.00);
        addService("Silk Press / Blowout", 110, 85.00);
        addService("Ponytail / Half Up Half Down", 150, 100.00);
        addService("Medium Knotless Braids", 330, 250.00);
        addService("Large Knotless", 360, 220.00);
        addService("Jumbo Knotless", 240, 200.00);
        addService("Faux Locs", 300, 225.00);
        addService("Retwist", 95, 85.00);
        addService("All Over Color", 185, 180.00);
        addService("Double Process", 290, 275.00);
        addService("Add Curls", 10, 20.00);
        addService("Add Wash And Blowdry", 90, 50.00);
        addService("Take Down Service", 115, 50.00);
        addService("Add Haircut", 40, 25.00);
        addService("Deep Condition", 30, 15.00);
        addService("Retwist And Style", 180, 150.00);
        addService("Natural Braids / Twist", 185, 85.00);
        addService("Wig Install", 150, 125.00);
        addService("Root Touch Up", 175, 150.00);

        Hairstylist camille = new Hairstylist(
            nextHairstylistId(),
            "Camille",
            "Crumpton",
            "704-555-0180",
            "camille@etherealcrown.com",
            "Silk presses, quick weaves, braids, color, and loc maintenance"
        );
        hairstylists.add(camille);
    }

    private Service addService(String name, int durationMinutes, double price) {
        Service service = new Service(nextServiceId(), name, durationMinutes, price);
        services.add(service);
        return service;
    }

    private String nextClientId() {
        String id = "C" + clientCounter;
        clientCounter += 1;
        return id;
    }

    private String nextHairstylistId() {
        String id = "H" + hairstylistCounter;
        hairstylistCounter += 1;
        return id;
    }

    private String nextServiceId() {
        String id = "S" + serviceCounter;
        serviceCounter += 1;
        return id;
    }

    private String nextAppointmentId() {
        String id = "A" + appointmentCounter;
        appointmentCounter += 1;
        return id;
    }
}
