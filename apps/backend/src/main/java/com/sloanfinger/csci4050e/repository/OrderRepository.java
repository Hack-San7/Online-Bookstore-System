package com.sloanfinger.csci4050e.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sloanfinger.csci4050e.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
