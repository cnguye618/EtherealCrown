package com.etherealcrown.booking.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Hairstylist extends User {
    private final String specialty;
    private final List<Appointment> appointments;

    public Hairstylist(
        String userId,
        String firstName,
        String lastName,
        String phoneNumber,
        String emailAddress,
        String specialty
    ) {
        super(userId, firstName, lastName, phoneNumber, emailAddress);
        this.specialty = specialty;
        this.appointments = new ArrayList<Appointment>();
    }

    public String getSpecialty() {
        return specialty;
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
        return getUserId() + " - " + getFullName() + " | Specialty: " + specialty;
    }
}
