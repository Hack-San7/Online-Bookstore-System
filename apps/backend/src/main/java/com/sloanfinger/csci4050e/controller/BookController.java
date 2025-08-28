package com.sloanfinger.csci4050e.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sloanfinger.csci4050e.model.Author;
import com.sloanfinger.csci4050e.model.Book;
import com.sloanfinger.csci4050e.model.BookUpdate;
import com.sloanfinger.csci4050e.repository.AuthorRepository;
import com.sloanfinger.csci4050e.repository.BookRepository;

@RestController
@RequestMapping("/books")
public class BookController {
  @Autowired
  private BookRepository bookRepo;

  @Autowired
  private AuthorRepository authorRepo;

  @GetMapping("/coming-soon")
  public List<Book> getComingSoon() {
    return bookRepo.findByReleaseDateAfter(LocalDate.now());
  }

  /**
   * - Returns the top 5 books sorted by num sold
   * - This should only be a temporary fix for featured books
   * - Come through later to allow for getting the top n books
   * - Also add secondary sorting based on rating (if two books
   * have the same number sold, sort by rating)
   */
  @GetMapping("/featured")
  public List<Book> getFeatured() {
    return bookRepo.findTop5ByOrderByQuantitySoldDesc();
  }

  @GetMapping("/books/{id}")
  public Book getBookById(@PathVariable long id) {
    return bookRepo.findById(id).orElse(null);
  }

  @GetMapping("/search-subject")
  public List<Book> getBySubject(String query) {
    return bookRepo.findBySubjectIgnoreCaseContaining(query);
  }

  @GetMapping("/search-title")
  public List<Book> getByTitle(String query) {
    return bookRepo.findByTitleIgnoreCaseContaining(query);
  }

  @GetMapping("/search-isbn")
  public List<Book> getByISBN(String query) {
    return bookRepo.findByIsbnIgnoreCase(query);
  }

  @GetMapping("/search-author")
  public List<Book> getByAuthor(String query) {
    if (query == null || query.isEmpty()) {
      return new ArrayList<>();
    }

    String[] nameSplit = query.trim().split(" ");
    List<Author> authors = (nameSplit.length > 1)
        ? authorRepo.findDistinctByFirstNameIgnoreCaseAndLastNameIgnoreCase(nameSplit[0], nameSplit[1])
        : authorRepo.findByFirstNameIgnoreCaseOrLastNameIgnoreCase(nameSplit[0], nameSplit[0]);

    return authors.stream().flatMap(author -> author.getBooks().stream()).toList();
  }

  @PostMapping
  public Book createBook(@RequestBody Book book) {
    return bookRepo.save(book);
  }

  @PatchMapping("/{id}")
  public ResponseEntity<Book> updateBook(@PathVariable long id, @RequestBody BookUpdate bookUpdates) {
    return bookRepo.findById(id)
        .map(book -> {
          if (bookUpdates.getTitle() != null) {
            book.setTitle(bookUpdates.getTitle());
          }
          if (bookUpdates.getDescription() != null) {
            book.setDescription(bookUpdates.getDescription());
          }
          if (bookUpdates.getISBN() != null) {
            book.setISBN(bookUpdates.getISBN());
          }
          if (bookUpdates.getCoverPicture() != null) {
            book.setCoverPicture(bookUpdates.getCoverPicture());
          }
          if (bookUpdates.getEdition() != null) {
            book.setEdition(bookUpdates.getEdition());
          }
          if (bookUpdates.getPublisher() != null) {
            book.setPublisher(bookUpdates.getPublisher());
          }
          if (bookUpdates.getPublicationYear() != null) {
            book.setPublicationYear(bookUpdates.getPublicationYear());
          }
          if (bookUpdates.getQuantityStocked() != null) {
            book.setQuantityStocked(bookUpdates.getQuantityStocked());
          }
          if (bookUpdates.getQuantitySold() != null) {
            book.setQuantitySold(bookUpdates.getQuantitySold());
          }
          if (bookUpdates.getRestockThreshold() != null) {
            book.setRestockThreshold(bookUpdates.getRestockThreshold());
          }
          if (bookUpdates.getBuyingPrice() != null) {
            book.setBuyingPrice(bookUpdates.getBuyingPrice());
          }
          if (bookUpdates.getSellingPrice() != null) {
            book.setSellingPrice(bookUpdates.getSellingPrice());
          }
          if (bookUpdates.getRating() != null) {
            book.setRating(bookUpdates.getRating());
          }
          if (bookUpdates.getSubject() != null) {
            book.setSubject(bookUpdates.getSubject());
          }
          if (bookUpdates.getReleaseDate() != null) {
            book.setReleaseDate(bookUpdates.getReleaseDate());
          }
          Book savedBook = bookRepo.save(book);
          return ResponseEntity.ok(savedBook);
        })
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteBook(@PathVariable long id) {
    if (bookRepo.existsById(id)) {
      bookRepo.deleteById(id);
      return ResponseEntity.noContent().build();
    } else {
      return ResponseEntity.notFound().build();
    }
  }
}
