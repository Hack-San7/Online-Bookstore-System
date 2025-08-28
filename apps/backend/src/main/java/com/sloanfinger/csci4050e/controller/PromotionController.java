package com.sloanfinger.csci4050e.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sloanfinger.csci4050e.model.Promotion;
import com.sloanfinger.csci4050e.model.User;
import com.sloanfinger.csci4050e.repository.PromotionRepository;
import com.sloanfinger.csci4050e.repository.UserRepository;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/promotions")
public class PromotionController {

    @Autowired
    private PromotionRepository promotionRepository;

    @Autowired
    private UserRepository userRepository;


    @GetMapping("/all")
    public List<Promotion> getPromotions() {
        return promotionRepository.findAll();
    }

    @GetMapping("/{code}")
    public ResponseEntity<?> getPromotionByCode(@PathVariable String code) {
        Optional<Promotion> promotion = promotionRepository.findById(code);
        if (promotion.isPresent()) {
            return ResponseEntity.ok(promotion.get());
        } else {
            return ResponseEntity.status(404).body("Promotion not found.");
        }
    }

    // POST /promotions — admin creates promotion, emails it to opted-in users
    @PostMapping
    public ResponseEntity<?> createPromotion(@RequestBody Promotion promotion) {
        if (promotionRepository.existsById(promotion.getPromoCode())) {
            return ResponseEntity.badRequest().body("Promotion with this code already exists.");
        }

        // Lock promotion (mark it as sent to prevent future edits)
        promotion.setSent(true);
        promotionRepository.save(promotion);

        // Find all opted-in user emails
        List<String> recipientEmails = userRepository.findAll().stream()
                .filter(User::isPromotionalEmailsOptIn)
                .map(User::getEmail)
                .collect(Collectors.toList());

        // Simulate email sending (replace with real email logic if needed)
        System.out.println("Sending promotion to opted-in users:");
        recipientEmails.forEach(System.out::println);

        // Return promotion info and emails
        return ResponseEntity.ok(new PromotionResponse(promotion, recipientEmails));
    }

    // Inner static class to wrap response for POST /promotions
    static class PromotionResponse {
        public String promoCode;
        public String description;
        public double percentage;
        public String startDateTime;
        public String endDateTime;
        public List<String> recipients;

        public PromotionResponse(Promotion promo, List<String> emails) {
            this.promoCode = promo.getPromoCode();
            this.description = promo.getDescription();
            this.percentage = promo.getPercentage();
            this.startDateTime = promo.getStartDateTime().toString();
            this.endDateTime = promo.getEndDateTime().toString();
            this.recipients = emails;
        }
    }

    
}
