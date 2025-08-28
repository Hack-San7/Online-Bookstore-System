package com.sloanfinger.csci4050e.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sloanfinger.csci4050e.model.Session;

public interface SessionRepository extends JpaRepository<Session, Long> {

}
