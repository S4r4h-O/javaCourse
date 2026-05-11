package com.shefani;

import java.util.Objects;

public class Place {

  protected String name;
  protected String type;

  public Place(String name) {
    this.name = name;
    this.type = "Place";
  }

  public Place(String name, String type) {
    this.name = Objects.requireNonNull(name, "Name must not be null");
    this.type = Objects.requireNonNull(type, "Type must not be null");
  }

  public String getName() {
    return name;
  }

  public String getType() {
    return type;
  }
}
