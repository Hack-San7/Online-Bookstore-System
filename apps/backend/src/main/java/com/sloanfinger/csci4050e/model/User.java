package com.sloanfinger.csci4050e.model;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.sloanfinger.csci4050e.repository.ItemRepository;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "users")
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  public Long getId() {
    return this.id;
  }

  public static enum Status {
    SUSPENDED, INACTIVE, ACTIVE
  }

  @NotNull
  private Status status = Status.INACTIVE;

  public Status getStatus() {
    return this.status;
  }

  public void setStatus(final Status status) {
    this.status = status;
  }

  public static enum Role {
    CUSTOMER, ADMIN
  }

  @NotNull
  private Role role;

  public Role getRole() {
    return this.role;
  }

  public void setRole(final Role role) {
    this.role = role;
  }

  /**
   * Checks if a user is authorized with the provided roles
   * 
   * @param status The status to compare (providing `null` bypasses this check)
   * @param role   The role to compare (providing `null` bypasses this check)
   * @return True if the user has the provided status or higher AND the provided
   *         role or higher. For example, if a user has a status of `inactive` and
   *         a role of `customer`, `user.authorize(Status.SUSPENDED,
   *         Role.CUSTOMER)` will return true, but
   *         `user.authorize(Status.INACTIVE, Role.ADMIN)` will return false.
   */
  public boolean authorize(final Status status, final Role role) {
    return (status == null || status.compareTo(this.status) <= 0) && (role == null || role.compareTo(this.role) <= 0);
  }

  @NotNull
  private String firstName;

  public String getFirstName() {
    return this.firstName;
  }

  public void setFirstName(final String firstName) {
    this.firstName = firstName;
  }

  @NotNull
  private String lastName;

  public String getLastName() {
    return this.lastName;
  }

  public void setLastName(final String lastName) {
    this.lastName = lastName;
  }

  @NotNull
  @Column(unique = true)
  private String email;

  public String getEmail() {
    return this.email;
  }

  public void setEmail(final String email) {
    this.email = email;
  }

  @NotNull
  private String password; // Hashed

  public void setPassword(final String password) {
    this.password = new BCryptPasswordEncoder().encode(password);
  }

  /**
   * Authenticates a user by their password
   * 
   * @param password The password to compare against the saved hash
   * @return True, if the provided raw password attempt matches the saved hash;
   *         false, otherwise
   */
  public boolean authenticate(final String password) {
    return new BCryptPasswordEncoder().matches(password, this.password);
  }

  @NotNull
  @OneToMany
  private Set<Order> orders = new HashSet<>();

  public Set<Order> getOrders() {
    return this.orders;
  }

  public void addOrder(Order order) {
    orders.add(order);
  }

  @NotNull
  @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
  private Address address;

  public Address getAddress() {
    return this.address;
  }
  
  public void setAddress(Address address) {
    this.address = address;
  }


  @NotNull
  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<PaymentCard> paymentCards = new HashSet<>();

  public Set<PaymentCard> getPaymentCards() {
    return this.paymentCards;
  }

  @NotNull
  @OneToMany
  private Set<Session> sessions = new HashSet<>();

  public Set<Session> getSessions() {
    return this.sessions;
  }

  @NotNull
  @OneToMany
  private Set<Item> bag = new HashSet<>();

  public Set<Item> getBag() {
    return this.bag;
  }

  public void emptyBag() {
    bag = new HashSet<>();
  }

  public void addBook(Book book) {
    for (Item item : bag) {
        if (item.getBook().getId().equals(book.getId())) {
            item.setQuantity(item.getQuantity() + 1);
            return;
        }
    }

    Item newItem = new Item();
    newItem.setBook(book);
    newItem.setUser(this); 
    newItem.setQuantity(1);
    newItem.setPricePaid(book.getSellingPrice()); 

    bag.add(newItem);
  }

  

  @Embedded
  private Verification verification;

  /**
   * Compares the provided raw token attempt to the stored hash. As a side effect,
   * if the verification is successful, then the user's status will be set to
   * `Status.ACTIVE`
   * 
   * @param token The raw token attempt
   * @return True if the tokens match, false otherwise
   * @throws Verification.Expired The token has expired
   */
  public boolean activate(final String token) throws Verification.Expired {
    if (verification.authenticate(token)) {
      this.status = Status.ACTIVE;
      return true;
    }

    return false;
  }

  @NotNull
  private boolean promotionalEmailsOptIn = false;

  public boolean isPromotionalEmailsOptIn() {
    return promotionalEmailsOptIn;
  }

  public void setPromotionalEmailsOptIn(boolean promotionalEmailsOptIn) {
    this.promotionalEmailsOptIn = promotionalEmailsOptIn;
  }
}
