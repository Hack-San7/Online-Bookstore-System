package com.sloanfinger.csci4050e.model;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "orders")
public class Order {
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

  public void setUser(User user) {
    this.user = user;
  }

  @NotNull
  private LocalDateTime created;

  public LocalDateTime getCreated() {
    return this.created;
  }

  public void setCreated(LocalDateTime created) {
    this.created = created;
  }

  @NotNull
  private LocalDateTime lastUpdated;

  public LocalDateTime getLastUpdated() {
    return this.lastUpdated;
  }

  public void setLastUpdated(final LocalDateTime lastUpdated) {
    this.lastUpdated = lastUpdated;
  }

  public static enum Status {
    CONFIRMED
  }

  @NotNull
  private Status status;

  public Status getStatus() {
    return this.status;
  }

  public void setStatus(final Status status) {
    this.status = status;
    this.setLastUpdated(LocalDateTime.now());
  }

  @NotNull
  @ManyToMany
  private Set<Item> items = new HashSet<>();

  public Set<Item> getItems() {
    return this.items;
  }

  public void addItems(Set<Item> newItems) {
    double promoMultiplier = 1;
    for (Promotion promo : promotions) {
      if (promo.getEndDateTime().isAfter(LocalDateTime.now())) {
        promoMultiplier *= promo.getPercentage();
      }
    }
    for (Item item : newItems) {
      item.setPricePaid(item.getBook().getSellingPrice() * (1 - promoMultiplier));
      items.add(item);
    }
  }

  @NotNull
  @ManyToMany
  private Set<Promotion> promotions = new HashSet<>();

  public Set<Promotion> getPromotions() {
    return this.promotions;
  }

  public void addPromotion(Promotion newPromotion) {
    promotions.add(newPromotion);
  }

  @NotNull
  @ManyToOne
  private Address shippingAddress;

  public Address getShippingAddress() {
    return this.shippingAddress;
  }

  public void setShippingAddress(Address shippingAddress) {
    this.shippingAddress = shippingAddress;
  }

  @NotNull
  @ManyToOne
  private PaymentCard paymentCard;

  public PaymentCard getPaymentCard() {
    return this.paymentCard;
  }

  public void setPaymentCard(PaymentCard paymentCard) {
    this.paymentCard = paymentCard;
  }
}