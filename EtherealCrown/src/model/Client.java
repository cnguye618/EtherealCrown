package com.etherealcrown.booking.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Client extends User {
    private final List<Appointment> appointments;

    public Client(String userId, String firstName, String lastName, String phoneNumber, String emailAddress) {
        super(userId, firstName, lastName, phoneNumber, emailAddress);
        this.appointments = new ArrayList<Appointment>();
    }

    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    public void removeAppointment(Appointment appointment) {
        appointments.remove(appointment);
    }

    public List<Appointment> getAppointments() {
        return Collections.unmodifiableList(appointments);
    }

    @Override
    public String toString() {
        return getUserId() + " - " + getFullName() + " (" + getEmailAddress() + ")";
    }
}
