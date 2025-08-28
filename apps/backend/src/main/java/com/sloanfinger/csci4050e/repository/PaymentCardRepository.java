package com.sloanfinger.csci4050e.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sloanfinger.csci4050e.model.PaymentCard;

public interface PaymentCardRepository extends JpaRepository<PaymentCard, Long> {

}
