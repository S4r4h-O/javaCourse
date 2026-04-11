package com.shefani.orders;

import java.util.Objects;

interface Notifier {

  void notify(String message);
}

class Notificator {

  private final String name;
  private final String id;

  public Notificator(String name, String id) {
    this.name = Objects.requireNonNull(name, "Notificator must have a name");
    this.id = Objects.requireNonNull(id, "Notificator must have an id");
  }

  public String getName() {
    return name;
  }

  public String getId() {
    return id;
  }
}

class EmailNotificator extends Notificator implements Notifier {

  public EmailNotificator(String name, String id) {
    super(name, id);
  }

  @Override
  public void notify(String message) {
    System.out.println("Emailing " + message);
  }
}

class SMSNotificator extends Notificator implements Notifier {

  public SMSNotificator(String name, String id) {
    super(name, id);
  }

  @Override
  public void notify(String message) {
    System.out.println("Sending SMS " + message);
  }
}

class PushNotificator extends Notificator implements Notifier {

  public PushNotificator(String name, String id) {
    super(name, id);
  }

  @Override
  public void notify(String message) {
    System.out.println("Pushing notification " + message);
  }
}

// Dummy class
record Product(String id, String name, double price) {

  Product(String id, String name, double price) {
    this.id = Objects.requireNonNull(id, "Product must have an id");
    this.name = Objects.requireNonNull(name, "Product must have a name");
    this.price = price;
  }
}

public record OrderProcessor(Product product, Notifier notifier) {

  public OrderProcessor(Product product, Notifier notifier) {
    this.product = Objects.requireNonNull(product, "Must provide a product");
    this.notifier = Objects.requireNonNull(notifier, "Must provide a notifier");
  }
}
