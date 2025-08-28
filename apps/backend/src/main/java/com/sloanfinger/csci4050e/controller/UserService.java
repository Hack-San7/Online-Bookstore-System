package com.sloanfinger.csci4050e.controller;

import org.springframework.stereotype.Service;

import com.sloanfinger.csci4050e.model.User;
import com.sloanfinger.csci4050e.repository.UserRepository;

import java.util.Optional;

@Service
public class UserService {
  private final UserRepository userRepository;

  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  public User editPassword(long uuid, String newPassword) {
    Optional<User> optionalUser = userRepository.findById(uuid);
    if (!optionalUser.equals(Optional.empty())) {
      User user = optionalUser.get();
      user.setPassword(newPassword);
      userRepository.save(user);
      return user;
    }
    return null;
 }
}
