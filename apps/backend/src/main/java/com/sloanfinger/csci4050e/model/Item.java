package com.sloanfinger.csci4050e.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "items")
@IdClass(ItemId.class)
public class Item {
  @Id
  @ManyToOne
  private User user;

  public User getUser() {
    return this.user;
  }

  public void setUser(User user) {
    this.user = user;
  }

  @Id
  @ManyToOne
  private Book book;

  public Book getBook() {
    return this.book;
  }

  public void setBook(Book book) {
    this.book = book;
  }

  @NotNull
  private int quantity;

  public int getQuantity() {
    return this.quantity;
  }

  public void setQuantity(final int quantity) {
    if (quantity <= 0) {
      throw new IllegalArgumentException("Quantity must be positive.");
    }

    this.quantity = quantity;
  }

  private double pricePaid;

  public double getPricePaid() {
    return this.pricePaid;
  }

  public void setPricePaid(final double pricePaid) {
    this.pricePaid = pricePaid;
  }
}