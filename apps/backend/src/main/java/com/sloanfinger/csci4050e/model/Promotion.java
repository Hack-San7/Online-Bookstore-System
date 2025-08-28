package com.sloanfinger.csci4050e.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "promotions")
public class Promotion {
  @Id
  private String promoCode;

  public String getPromoCode() {
    return this.promoCode;
  }

  @NotNull
  private String description;

  public String getDescription() {
    return this.description;
  }

  @NotNull
  private double percentage;

  // 0 <= percentage <= 1
  // Ex. 75% = 0.75
  public double getPercentage() {
    return this.percentage;
  }

  @NotNull
  private LocalDateTime startDateTime;

  public LocalDateTime getStartDateTime() {
    return this.startDateTime;
  }

  @NotNull
  private LocalDateTime endDateTime;

  public LocalDateTime getEndDateTime() {
    return this.endDateTime;
  }

  @NotNull
  private boolean sent = false;
  
  public boolean isSent() {
    return sent;
  }

  public void setSent(boolean sent) {
    this.sent = sent;
  }
}