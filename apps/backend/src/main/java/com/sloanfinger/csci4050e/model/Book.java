package com.sloanfinger.csci4050e.model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "books")
public class Book {
  @Id
  @NotNull
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  public Long getId() {
    return this.id;
  }

  @NotNull
  @ManyToMany
  private Set<Author> authors = new HashSet<>();

  public Set<Author> getAuthors() {
    return this.authors;
  }

  private String isbn;

  public String getISBN() {
    return this.isbn;
  }

  public void setISBN(String isbn) {
    this.isbn = isbn;
  }

  @NotNull
  private String title;

  public String getTitle() {
    return this.title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  @NotNull
  private String description;

  public String getDescription() {
    return this.description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  private String coverPicture;

  public String getCoverPicture() {
    return this.coverPicture;
  }

  public void setCoverPicture(final String coverPicture) {
    this.coverPicture = coverPicture;
  }

  private String edition;

  public String getEdition() {
    return this.edition;
  }

  public void setEdition(final String edition) {
    this.edition = edition;
  }

  private String publisher;

  public String getPublisher() {
    return this.publisher;
  }

  public void setPublisher(final String publisher) {
    this.publisher = publisher;
  }

  private Integer publicationYear;

  public Integer getPublicationYear() {
    return this.publicationYear;
  }

  public void setPublicationYear(final Integer publicationYear) {
    this.publicationYear = publicationYear;
  }

  @NotNull
  private Integer quantityStocked;

  public Integer getQuantityStocked() {
    return this.quantityStocked;
  }

  public void setQuantityStocked(final Integer quantityStocked) {
    this.quantityStocked = quantityStocked;
  }

  @NotNull
  private Integer quantitySold;

  public Integer getQuantitySold() {
    return this.quantitySold;
  }

  public void setQuantitySold(final Integer quantitySold) {
    this.quantitySold = quantitySold;
  }

  @NotNull
  private Integer restockThreshold;

  public Integer getRestockThreshold() {
    return this.restockThreshold;
  }

  public void setRestockThreshold(final Integer restockThreshold) {
    this.restockThreshold = restockThreshold;
  }

  @NotNull
  private Double buyingPrice;

  public Double getBuyingPrice() {
    return this.buyingPrice;
  }

  public void setBuyingPrice(final Double buyingPrice) {
    this.buyingPrice = buyingPrice;
  }

  @NotNull
  private Double sellingPrice;

  public Double getSellingPrice() {
    return this.sellingPrice;
  }

  public void setSellingPrice(final Double sellingPrice) {
    this.sellingPrice = sellingPrice;
  }

  private Double rating;

  @NotNull
  public Double getRating() {
    return this.rating;
  }

  public void setRating(final Double rating) {
    this.rating = rating;
  }

  @NotNull
  private String subject;

  public String getSubject() {
    return this.subject;
  }

  public void setSubject(final String subject) {
    this.subject = subject;
  }

  @NotNull
  private LocalDate releaseDate;

  public LocalDate getReleaseDate() {
    return this.releaseDate;
  }

  public void setReleaseDate(final LocalDate releaseDate) {
    this.releaseDate = releaseDate;
  }
}
