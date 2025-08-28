package com.sloanfinger.csci4050e.model;

import java.time.LocalDateTime;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "sessions")
public class Session {
  public static class Expired extends Exception {

  }

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  public Long getId() {
    return this.id;
  }

  @NotNull
  @ManyToOne
  private User user;

  public User getUser() {
    return this.user;
  }

  @NotNull
  private String token;

  public Session(User user, String token) {
    this.user = user;
    this.token = token;
  }

  @NotNull
  private LocalDateTime expiration;

  /**
   * Compares a raw token to the saved hash
   * 
   * @param token The raw token to compare to the saved hash
   * @return True, if the provided raw token matches the saved hash; false,
   *         otherwise
   * @throws Verification.Expired If the token is expired
   */
  public boolean authenticate(final String token) throws Session.Expired {
    if (LocalDateTime.now().compareTo(this.expiration) > 0) {
      throw new Session.Expired();
    }

    if (!(new BCryptPasswordEncoder().matches(token, this.token))) {
      return false;
    }

    this.expiration = LocalDateTime.now().plusDays(7);
    return true;
  }
}