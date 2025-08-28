package com.sloanfinger.csci4050e.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.keygen.KeyGenerators;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sloanfinger.csci4050e.model.Session;
import com.sloanfinger.csci4050e.model.User;
import com.sloanfinger.csci4050e.repository.SessionRepository;
import com.sloanfinger.csci4050e.repository.UserRepository;

@RestController
@RequestMapping("/sessions")
public class SessionController {

    @Autowired
    private SessionRepository sessionRepo;
    @Autowired
    private UserRepository userRepo;

    @PostMapping
    public ResponseEntity<?> createSession(String email, String password) {
        Optional<User> user = userRepo.findByEmail(email);
        if (!user.equals(Optional.empty()) && user.get().authenticate(password)) {
            String keygen = KeyGenerators.string().generateKey();
            String token = new BCryptPasswordEncoder().encode(keygen);
            sessionRepo.save(new Session(user.get(), token));
            return ResponseEntity.ok(keygen);
        }
        return ResponseEntity.badRequest().build();
    }
}