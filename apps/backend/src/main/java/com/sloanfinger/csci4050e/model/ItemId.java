package com.sloanfinger.csci4050e.model;

import java.io.Serializable;
import java.util.Objects;

public class ItemId implements Serializable {
  private User user;
  private Book book;

  public ItemId() {

  }

  public ItemId(final User user, final Book book) {
    this.user = user;
    this.book = book;
  }

  @Override
  public boolean equals(final Object unknown) {
    if (unknown == null || !(unknown instanceof ItemId)) {
      return false;
    }

    final ItemId other = (ItemId) unknown;
    return (this.user.getId() == other.user.getId()) || (this.book.getId() == other.book.getId());
  }

  @Override
  public int hashCode() {
    return Objects.hash(this.user.getId(), this.book.getId());
  }
}
