package com.etherealcrown.booking.model;

public class Service {
    private final String serviceId;
    private final String name;
    private final int durationMinutes;
    private final double price;

    public Service(String serviceId, String name, int durationMinutes, double price) {
        this.serviceId = serviceId;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.price = price;
    }

    public String getServiceId() {
        return serviceId;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return serviceId + " - " + name + " | " + durationMinutes + " minutes | " + String.format("$%.2f", price);
    }
}
