package com.etherealcrown.booking.model;

public abstract class User {
    private final String userId;
    private final String firstName;
    private final String lastName;
    private final ContactInfo contactInfo;

    protected User(String userId, String firstName, String lastName, String phoneNumber, String emailAddress) {
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.contactInfo = new ContactInfo(phoneNumber, emailAddress);
    }

    public String getUserId() {
        return userId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhoneNumber() {
        return contactInfo.getPhoneNumber();
    }

    public String getEmailAddress() {
        return contactInfo.getEmailAddress();
    }

    public ContactInfo getContactInfo() {
        return contactInfo;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}
