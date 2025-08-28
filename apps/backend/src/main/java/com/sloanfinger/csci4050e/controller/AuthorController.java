package com.sloanfinger.csci4050e.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sloanfinger.csci4050e.model.Author;
import com.sloanfinger.csci4050e.repository.AuthorRepository;
import com.sloanfinger.csci4050e.repository.BookRepository;

@RestController
@RequestMapping("/authors")
public class AuthorController {
  @Autowired
  private BookRepository bookRepo;

  @Autowired
  private AuthorRepository authorRepo;

  public AuthorController(BookRepository bookRepo, AuthorRepository authorRepo) {
    this.bookRepo = bookRepo;
    this.authorRepo = authorRepo;
  }

  @GetMapping("/find-by-last-name")
  public List<Author> getComingSoon(String lastName) {
    return authorRepo.findByLastName(lastName);
  }
}