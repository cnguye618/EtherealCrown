package com.etherealcrown.booking.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Appointment {
    private static final DateTimeFormatter DISPLAY_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final String appointmentId;
    private final Client client;
    private final Hairstylist hairstylist;
    private final Service service;
    private final LocalDateTime appointmentDateTime;
    private AppointmentStatus status;

    public Appointment(
        String appointmentId,
        Client client,
        Hairstylist hairstylist,
        Service service,
        LocalDateTime appointmentDateTime,
        AppointmentStatus status
    ) {
        this.appointmentId = appointmentId;
        this.client = client;
        this.hairstylist = hairstylist;
        this.service = service;
        this.appointmentDateTime = appointmentDateTime;
        this.status = status;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public Client getClient() {
        return client;
    }

    public Hairstylist getHairstylist() {
        return hairstylist;
    }

    public Service getService() {
        return service;
    }

    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public String getFormattedDateTime() {
        return appointmentDateTime.format(DISPLAY_FORMATTER);
    }

    @Override
    public String toString() {
        return appointmentId
            + " | "
            + getFormattedDateTime()
            + " | Client: "
            + client.getFullName()
            + " | Booked With: "
            + hairstylist.getFullName()
            + " | Service: "
            + service.getName()
            + " | Status: "
            + status;
    }
}
