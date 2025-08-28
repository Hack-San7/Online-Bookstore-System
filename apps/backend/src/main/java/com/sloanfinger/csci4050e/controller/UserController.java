package com.sloanfinger.csci4050e.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sloanfinger.csci4050e.dto.CreateAccountRequest;
import com.sloanfinger.csci4050e.dto.CreateAccountRequest.AddressDto;

import com.sloanfinger.csci4050e.dto.EditUserRequest;
import com.sloanfinger.csci4050e.dto.OrderRequest;
import java.util.List;
import com.sloanfinger.csci4050e.model.User;
import com.sloanfinger.csci4050e.dto.CreateAccountRequest.PaymentCardDto;
import com.sloanfinger.csci4050e.model.Address;
import com.sloanfinger.csci4050e.model.Book;
import com.sloanfinger.csci4050e.model.Order;
import com.sloanfinger.csci4050e.model.PaymentCard;
import com.sloanfinger.csci4050e.repository.BookRepository;
import com.sloanfinger.csci4050e.repository.OrderRepository;
import com.sloanfinger.csci4050e.repository.PaymentCardRepository;
import com.sloanfinger.csci4050e.repository.UserRepository;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/users")
public class UserController {

  @Autowired
  private UserRepository userRepository;
  private UserService userService;
  
  @Autowired
  private BookRepository bookRepository;
  
  @Autowired
  private PaymentCardRepository paymentCardRepository;

  @Autowired OrderRepository orderRepository;

  @GetMapping("/createAccount")
  public ResponseEntity<?> getAllUsers() {
    List<User> users = userRepository.findAll();
    return ResponseEntity.ok(users);
  }


  @PostMapping("/createAccount")
  public ResponseEntity<?> createAccount(@Valid @RequestBody CreateAccountRequest request) {
    // Check if user already exists
    if (userRepository.findByEmail(request.getEmail()).isPresent()) {
      return ResponseEntity.badRequest().body("Email already registered.");
    }

    // Create and configure user
    User user = new User();
    user.setFirstName(request.getFirstName());
    user.setLastName(request.getLastName());
    user.setEmail(request.getEmail());
    user.setPassword(request.getPassword()); // hashes inside setter
    user.setRole(User.Role.CUSTOMER);
    user.setStatus(User.Status.INACTIVE);

    // Optional Address
    if (request.getAddress() != null) {
      Address address = new Address();
      var a = request.getAddress();
      address.setAddressLine1(a.getAddressLine1());
      address.setAddressLine2(a.getAddressLine2());
      address.setCity(a.getCity());
      address.setState(a.getState());
      address.setZipCode(a.getZipCode());
      address.setZipPlusFour(a.getZipPlusFour());
      address.setUser(user);
    }

    // Optional Payment Card
    if (request.getPaymentCard() != null) {
      PaymentCard card = new PaymentCard();
      var c = request.getPaymentCard();
      card.setDescription(c.getDescription());
      card.setCardholderName(c.getCardholderName());
      card.setPrimaryAccountNumber(c.getCardNumber(), c.getSecurityCode());
      card.setExpirationMonth(c.getExpirationMonth(), c.getSecurityCode());
      card.setExpirationYear(c.getExpirationYear(), c.getSecurityCode());
      card.setUser(user);
      user.getPaymentCards().add(card); 
    }

    userRepository.save(user);

    return ResponseEntity.ok("User account created. Please verify your email.");
  }

  @PutMapping("/{id}/edit-password")
  public ResponseEntity<User> editPassword(long uuid, String newPassword) {
    User user = userService.editPassword(uuid, newPassword);
    if (user != null) {
      return ResponseEntity.ok(user);
    }
    return ResponseEntity.badRequest().build(); 
  }
  
  @PostMapping("/{userId}/bag/{bookId}")
  public ResponseEntity<?> addBookToBag(@PathVariable long userId, @PathVariable long bookId) {
    Optional<User> user = userRepository.findById(userId);
    Optional<Book> book = bookRepository.findById(bookId);
    if (!user.equals(Optional.empty()) && !book.equals(Optional.empty())) {
      user.get().addBook(book.get());
      userRepository.save(user.get());
      return ResponseEntity.ok(book);
    }
    return ResponseEntity.badRequest().build();
  }

  @PatchMapping("/{userId}")
  public ResponseEntity<?> editUserInfo(@PathVariable Long userId, @RequestBody EditUserRequest editRequest) {
    return userRepository.findById(userId).map(user -> {
        if (editRequest.getFirstName() != null) {
            user.setFirstName(editRequest.getFirstName());
        }
        if (editRequest.getLastName() != null) {
            user.setLastName(editRequest.getLastName());
        }
        
        userRepository.save(user);
        return ResponseEntity.ok("User information updated.");
    }).orElse(ResponseEntity.notFound().build());
  }

  @PostMapping("{userId}/payment-cards")
  public ResponseEntity<?> addPaymentCard(@PathVariable Long userId, @RequestBody PaymentCardDto paymentCard) {
    Optional<User> user = userRepository.findById(userId);
    if (user.isPresent()) {
      PaymentCard card = new PaymentCard();
      card.setDescription(paymentCard.getDescription());
      card.setCardholderName(paymentCard.getCardholderName());
      card.setPrimaryAccountNumber(paymentCard.getCardNumber(), paymentCard.getSecurityCode());
      card.setExpirationMonth(paymentCard.getExpirationMonth(), paymentCard.getSecurityCode());
      card.setExpirationYear(paymentCard.getExpirationYear(), paymentCard.getSecurityCode());
      card.setUser(user.get());
      paymentCardRepository.save(card);
      return ResponseEntity.ok(card);
    }
    return ResponseEntity.badRequest().build();
  }

  @DeleteMapping("/{userId}/payment-cards/{paymentCardId}")
  public ResponseEntity<?> deleteCard(@PathVariable Long userId, @PathVariable Long paymentCardId) {
    if (paymentCardRepository.existsById(paymentCardId)) {
      paymentCardRepository.deleteById(paymentCardId);
      return ResponseEntity.ok("Card deleted");
    }
    return ResponseEntity.badRequest().build();

  }

  @PutMapping("/{userId}/address")
  public ResponseEntity<?> editAddress(@PathVariable Long userId, @RequestBody AddressDto newAddress) {
    Optional<User> user = userRepository.findById(userId);
    if (user.isPresent()) {
      if (!newAddress.isValidState(newAddress.getState()) || !newAddress.isValidZipCode(newAddress.getZipCode())) {
        return ResponseEntity.badRequest().body("Invalid State / ZIP");
      }

      Address address = user.get().getAddress();
      
      if (address == null) {
        address = new Address();
        user.get().setAddress(address);
      }
      
      address.setAddressLine1(newAddress.getAddressLine1());
      address.setAddressLine2(newAddress.getAddressLine2());
      address.setCity(newAddress.getCity());
      address.setState(newAddress.getState());
      address.setZipCode(newAddress.getZipCode());
      address.setZipPlusFour(newAddress.getZipPlusFour());
      userRepository.save(user.get());
      return ResponseEntity.ok(address);
    }
    return ResponseEntity.badRequest().body("User does not exist");
  }

  @PostMapping("/{userId}/checkout")
  public ResponseEntity<?> completeOrder(@PathVariable Long userId, @RequestBody OrderRequest orderRequest) {
    Optional<User> user = userRepository.findById(userId);
    if (!user.isPresent()) {
      return ResponseEntity.badRequest().body("User does not exist.");
    }
    Address address = orderRequest.getAddress();
    if (orderRequest.isChangingAddress()) {
      ResponseEntity<?> addressResponse = editAddress(userId, orderRequest.getAddressDto());
      address = (Address)addressResponse.getBody();
    }
    PaymentCard paymentCard = orderRequest.getPaymentCard();
    if (orderRequest.isAddingPayment()) {
      ResponseEntity<?> paymentResponse = addPaymentCard(userId, orderRequest.getPaymentCardDto());
      paymentCard = (PaymentCard)paymentResponse.getBody();
    }

    Order order = new Order();
    order.addItems(user.get().getBag());
    order.addPromotion(orderRequest.getPromotion());
    order.setCreated(LocalDateTime.now());
    order.setLastUpdated(LocalDateTime.now());
    order.setPaymentCard(paymentCard);
    order.setShippingAddress(address);
    order.setUser(user.get());

    user.get().emptyBag();
    user.get().addOrder(order);

    orderRepository.save(order);
    return ResponseEntity.ok(order);
 }

  @PutMapping("/{userId}/status/{status}")
  public ResponseEntity<?> updateStatus(@PathVariable long userId, @PathVariable String status) {
    User user = userRepository.findById(userId).get();
    status = status.toUpperCase();
    if (user != null) {
      if (status.equals("ACTIVE") || status.equals("INACTIVE") || status.equals("SUSPENDED")) {
        user.setStatus(User.Status.valueOf(status));
        userRepository.save(user);
        return ResponseEntity.ok(user);
      }
      return ResponseEntity.badRequest().body("Invalid status");
    }
    return ResponseEntity.badRequest().body("User does not exist.");
  }
}

