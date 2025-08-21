package com.ssp.dto;

import java.util.Objects;

public class User {
  private String id;
  private String name;

  public User(String id, String name) {
    this.id = id;
    this.name = name;
  }

  @Override
  public boolean equals(Object otherUser) {
    if (this == otherUser) return true;
    if (otherUser == null || getClass() != otherUser.getClass()) return false;
    User user = (User) otherUser;

    return Objects.equals(id, user.id) && Objects.equals(name, user.name);
  }

  @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}
