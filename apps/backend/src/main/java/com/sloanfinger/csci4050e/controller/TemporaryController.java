package com.sloanfinger.csci4050e.controller;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sloanfinger.csci4050e.model.Author;
import com.sloanfinger.csci4050e.model.Book;
import com.sloanfinger.csci4050e.repository.AuthorRepository;
import com.sloanfinger.csci4050e.repository.BookRepository;

import jakarta.persistence.Entity;
import jakarta.validation.Valid;

@Entity
class BookStub extends Book {
  List<String> authorLastNames;

  public List<String> getAuthorLastNames() {
    return this.authorLastNames;
  }
}

class DummyData {
  List<BookStub> books;
  List<Author> authors;

  public List<BookStub> getBooks() {
    return this.books;
  }

  public List<Author> getAuthors() {
    return this.authors;
  }
}

@RestController
@RequestMapping("/temp")
public class TemporaryController {
  @Autowired
  private BookRepository bookRepo;

  @Autowired
  private AuthorRepository authorRepo;

  @PostMapping("/load-dummy-data")
  public void loadDummyData(@RequestBody @Valid DummyData data) {
    final int size = data.books.size();

    data.authors.forEach(author -> {
      authorRepo.save(author);
    });

    for (int i = 0; i < size; i++) {
      final BookStub book = data.books.get(i);
      final Set<Author> bookAuthors = book.getAuthors();

      book.authorLastNames.forEach(lastName -> {
        bookAuthors.stream().filter(author -> author.getLastName().equals(lastName)).forEach(bookAuthors::add);
      });

      bookRepo.save(book);
    }
  }
}