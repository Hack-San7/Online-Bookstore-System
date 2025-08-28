package com.sloanfinger.csci4050e.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sloanfinger.csci4050e.model.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
  List<Book> findByReleaseDateAfter(LocalDate date);

  List<Book> findTop5ByOrderByQuantitySoldDesc();

  List<Book> findBySubjectIgnoreCaseContaining(String subject);

  List<Book> findByTitleIgnoreCaseContaining(String title);

  List<Book> findByIsbnIgnoreCase(String isbn);
}
