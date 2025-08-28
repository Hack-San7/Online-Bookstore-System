package com.sloanfinger.csci4050e.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class CreateAccountRequest {

  @NotBlank
  private String firstName;

  @NotBlank
  private String lastName;

  @NotBlank
  @Email
  private String email;

  @NotBlank
  private String password;

  private AddressDto address;
  private PaymentCardDto paymentCard;

  // Getters and setters

  public AddressDto getAddress() {
    return address;
  }

  public void setAddress(AddressDto address) {
    this.address = address;
  }

  public PaymentCardDto getPaymentCard() {
    return paymentCard;
  }

  public void setPaymentCard(PaymentCardDto paymentCard) {
    this.paymentCard = paymentCard;
  }
  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public static class AddressDto {
    @NotBlank
    private String addressLine1;
   
    @NotBlank
    private String addressLine2;
   
    @NotBlank
    private String city;
   
    @NotBlank
    private String state;
   
    @NotBlank
    private String zipCode;
   
    @NotBlank
    private String zipPlusFour;

    public String getAddressLine1() {
      return addressLine1;
    }

    public void setAddressLine1(String addressLine1) {
      this.addressLine1 = addressLine1;
    }

    public String getAddressLine2() {
      return addressLine2;
    }

    public void setAddressLine2(String addressLine2) {
      this.addressLine2 = addressLine2;
    }

    public String getCity() {
      return city;
    }

    public void setCity(String city) {
      this.city = city;
    }

    public String getState() {
      return state;
    }

    public void setState(String state) {
      this.state = state;
    }

    public String getZipCode() {
      return zipCode;
    }

    public void setZipCode(String zipCode) {
      this.zipCode = zipCode;
    }
    public String getZipPlusFour() {
      return zipPlusFour;
    }

    public void setZipPlusFour(String zipPlusFour) {
      this.zipPlusFour = zipPlusFour;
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

  public static class PaymentCardDto {
    @NotBlank 
    private String description;
    
    @NotBlank 
    private String cardholderName;
    
    @NotBlank 
    private String cardNumber;
   
    @NotBlank 
    private int expirationMonth;
    
    @NotBlank 
    private int expirationYear;
    
    @NotBlank 
    private int securityCode;

    public String getDescription() {
      return description;
    }

    public void setDescription(String description) {
      this.description = description;
    }

    public String getCardholderName() {
      return cardholderName;
    }

    public void setCardholderName(String cardholderName) {
      this.cardholderName = cardholderName;
    }

    public String getCardNumber() {
      return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
      this.cardNumber = cardNumber;
    }

    public int getExpirationMonth() {
      return expirationMonth;
    }

    public void setExpirationMonth(int expirationMonth) {
      this.expirationMonth = expirationMonth;
    }

    public int getExpirationYear() {
      return expirationYear;
    }

    public void setExpirationYear(int expirationYear) {
      this.expirationYear = expirationYear;
    }

    public int getSecurityCode() {
      return securityCode;
    }

    public void setSecurityCode(int securityCode) {
      this.securityCode = securityCode;
    }
  }
}
