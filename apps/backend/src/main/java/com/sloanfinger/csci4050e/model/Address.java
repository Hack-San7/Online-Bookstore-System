package com.sloanfinger.csci4050e.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "addresses")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotNull
    @Column(name = "address_line1")
    private String addressLine1;

    @Column(name = "address_line2")
    private String addressLine2;

    @NotNull
    private String city;

    @NotNull
    private String state;

    @NotNull
    @Column(name = "zip_code")
    private String zipCode; // Changed from int to String to match CreateAccountRequest

    @Column(name = "zip_plus_four")
    private String zipPlusFour;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    // Removed orders relationship as Order entity is not defined

    // Default constructor
    public Address() {
    }

    // Constructor with required fields
    public Address(String addressLine1, String city, String state, String zipCode, User user) {
        this.addressLine1 = addressLine1;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.user = user;
    }

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getAddressLine1() {
        return this.addressLine1;
    }

    public void setAddressLine1(final String addressLine1) {
        this.addressLine1 = addressLine1;
    }

    public String getAddressLine2() {
        return this.addressLine2;
    }

    public void setAddressLine2(final String addressLine2) {
        this.addressLine2 = addressLine2;
    }

    public String getCity() {
        return this.city;
    }

    public void setCity(final String city) {
        this.city = city;
    }

    public String getState() {
        return this.state;
    }

    public void setState(final String state) {
        this.state = state;
    }

    public String getZipCode() {
        return this.zipCode;
    }

    public void setZipCode(final String zipCode) {
        this.zipCode = zipCode;
    }

    public String getZipPlusFour() {
        return this.zipPlusFour;
    }

    public void setZipPlusFour(final String zipPlusFour) {
        this.zipPlusFour = zipPlusFour;
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    // Utility method to get full address string
    public String getFullAddress() {
        StringBuilder address = new StringBuilder();
        address.append(addressLine1);

        if (addressLine2 != null && !addressLine2.trim().isEmpty()) {
            address.append(", ").append(addressLine2);
        }

        address.append(", ").append(city)
                .append(", ").append(state)
                .append(" ").append(zipCode);

        if (zipPlusFour != null && !zipPlusFour.trim().isEmpty()) {
            address.append("-").append(zipPlusFour);
        }

        return address.toString();
    }

    // Utility method to validate zip code format
    public boolean isValidZipCode(String zipCode) {
        return zipCode != null && zipCode.matches("\\d{5}(-\\d{4})?");
    }

    // Utility method to validate state format (2 letter state code)
    public boolean isValidState(String state) {
        return state != null && state.matches("[A-Z]{2}");
    }
}
