package com.sloanfinger.csci4050e.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sloanfinger.csci4050e.model.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {

}
