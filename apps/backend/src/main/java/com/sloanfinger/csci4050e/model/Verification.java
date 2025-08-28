package com.sloanfinger.csci4050e.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Base64;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.keygen.KeyGenerators;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;

@Embeddable
public class Verification implements Serializable {
  public static class Expired extends Exception {

  }

  /**
   * Creates a new token using secure random
   * @return A secure random-generated token encoded as a base64 string
   */
  public static String generateToken() {
    return Base64.getEncoder().encodeToString(KeyGenerators.secureRandom(32).generateKey());
  }

  @NotNull
  private String token;

  @NotNull
  private LocalDateTime expiration;

  public Verification() {

  }

  /**
   * Creates a new verification set to expire in two hours
   * @param token The raw token to hash and save
   */
  public Verification(final String token) {
    this.token = new BCryptPasswordEncoder().encode(token);
    this.expiration = LocalDateTime.now().plusHours(2);
  }

  /**
   * Compares a raw token to the saved hash
   * @param token The raw token to compare to the saved hash
   * @return True, if the provided raw token matches the saved hash; false, otherwise 
   * @throws Verification.Expired If the token is expired
   */
  public boolean authenticate(final String token) throws Verification.Expired {
    if (LocalDateTime.now().compareTo(this.expiration) > 0) {
      throw new Verification.Expired();
    }
  
    return new BCryptPasswordEncoder().matches(token, this.token);
  }
}