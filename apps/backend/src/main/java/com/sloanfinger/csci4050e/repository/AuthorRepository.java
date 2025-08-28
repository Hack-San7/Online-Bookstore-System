package com.sloanfinger.csci4050e.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sloanfinger.csci4050e.model.Author;

public interface AuthorRepository extends JpaRepository<Author, Long> {
  List<Author> findByLastName(String lastName);

  List<Author> findDistinctByFirstNameIgnoreCaseAndLastNameIgnoreCase(String firstName, String lastName);

  // "name" is repeated in order to compare it for both first and last name
  List<Author> findByFirstNameIgnoreCaseOrLastNameIgnoreCase(String name1, String name2);
}
