package com.sloanfinger.csci4050e.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sloanfinger.csci4050e.model.Promotion;

public interface PromotionRepository extends JpaRepository<Promotion, String> {
}
