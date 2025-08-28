
package com.sloanfinger.csci4050e.model;

import org.springframework.security.crypto.encrypt.Encryptors;
import org.springframework.security.crypto.keygen.KeyGenerators;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "payment_cards")
public class PaymentCard {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id")
  @JsonIgnore
  private User user;

  public User getUser() {
    return user;
  }

  public void setUser(User user) {
    this.user = user;
  }

  @NotNull
  private String description;

  public String getDescription() {
    return description;
  }

  public void setDescription(final String description) {
    this.description = description;
  }

  @NotNull
  private String cardholderName;

  public String getCardholderName() {
    return cardholderName;
  }

  public void setCardholderName(final String cardholderName) {
    this.cardholderName = cardholderName;
  }

  @NotNull
  private String primaryAccountNumber;

  public String decryptPrimaryAccountNumber(final int securityCode) {
    return Encryptors.text(String.valueOf(securityCode), KeyGenerators.string().generateKey())
        .decrypt(this.primaryAccountNumber);
  }

  public void setPrimaryAccountNumber(final String primaryAccountNumber, final int securityCode) {
    this.primaryAccountNumber = Encryptors.text(String.valueOf(securityCode), KeyGenerators.string().generateKey())
        .encrypt(primaryAccountNumber);
  }

  @NotNull
  private String expirationMonth;

  public int decryptExpirationMonth(final int securityCode) {
    return Integer.valueOf(Encryptors.text(String.valueOf(securityCode), KeyGenerators.string().generateKey())
        .decrypt(this.expirationMonth));
  }

  public void setExpirationMonth(final int expirationMonth, final int securityCode) {
    this.expirationMonth = Encryptors.text(String.valueOf(securityCode), KeyGenerators.string().generateKey())
        .encrypt(String.valueOf(expirationMonth));
  }

  @NotNull
  private String expirationYear;

  public int decryptExpirationYear(final int securityCode) {
    return Integer.valueOf(Encryptors.text(String.valueOf(securityCode), KeyGenerators.string().generateKey())
        .decrypt(this.expirationYear));
  }

  public void setExpirationYear(final int expirationYear, final int securityCode) {
    this.expirationYear = Encryptors.text(String.valueOf(securityCode), KeyGenerators.string().generateKey())
        .encrypt(String.valueOf(expirationYear));
  }
}