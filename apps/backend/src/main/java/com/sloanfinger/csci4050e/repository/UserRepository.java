package com.sloanfinger.csci4050e.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sloanfinger.csci4050e.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
  Optional<User> findByEmail(String email);
  Optional<User> findById(long id);
}
