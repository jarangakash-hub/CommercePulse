package com.commercepulse.model;
import java.time.LocalDate;

public class Customer {

    private int customerId;
    private String customerName;
    private String email;
    private String city;
    private LocalDate registrationDate;

    // Constructor
    public Customer(int customerId, String customerName,
                    String email, String city,
                    LocalDate registrationDate) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.email = email;
        this.city = city;
        this.registrationDate = registrationDate;
    }

    // Getters
    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmail() {
        return email;
    }

    public String getCity() {
        return city;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }
}
