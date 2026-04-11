package com.shefani.billing;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;

class PaymentGateway {

  private final String name;
  private final String id;
  private final LocalDate createdAt;

  public PaymentGateway(String name, String id) {
    this(name, id, LocalDate.now());
  }

  public PaymentGateway(String name, String id, LocalDate createdAt) {
    this.name = Objects.requireNonNull(name, "Payment Gateway must have a name");
    this.id = Objects.requireNonNull(id, "Payment Gateway must have an ID");
    this.createdAt = Objects.requireNonNull(createdAt, "Payment Gateway must have creation date");
  }

  public String getName() {
    return name;
  }

  public String getId() {
    return id;
  }

  public LocalDate getCreatedAt() {
    return createdAt;
  }
}

class PixGateway extends PaymentGateway implements Payable {

  public PixGateway(String name, String id) {
    super(name, id);
  }

  public PixGateway(String name, String id, LocalDate createdAt) {
    super(name, id, createdAt);
  }

  @Override
  public void pay(double amount) {
    System.out.printf("Paying amount R$%.2f via pix...%n", amount);
  }
}

class BoletoGateway extends PaymentGateway implements Payable {

  public BoletoGateway(String name, String id) {
    super(name, id);
  }

  public BoletoGateway(String name, String id, LocalDate createdAt) {
    super(name, id, createdAt);
  }

  @Override
  public void pay(double amount) {
    System.out.printf("Issuing boleto in the amount of R$%.2f...", amount);
  }
}

// Dummy class
class Product {

  private final String id;
  private final String name;
  private final LocalDate createdAt;
  private final double price;

  public Product(String id, String name, double price) {
    this(id, name, price, LocalDate.now());
  }

  public Product(String id, String name, double price, LocalDate createdAt) {
    this.id = Objects.requireNonNull(id, "Product must have an ID");
    this.name = Objects.requireNonNull(name, "Product must have a name");
    this.createdAt = Objects.requireNonNull(createdAt, "Product must have creation date");
    this.price = price;
  }

  public String getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public LocalDate getCreatedAt() {
    return createdAt;
  }

  public double getPrice() {
    return price;
  }
}

public record BillingProcessor(
    Optional<Loggable> logger, Optional<NotificationSender> notificator, Payable paymentProcessor) {

  public BillingProcessor(
      Optional<Loggable> logger,
      Optional<NotificationSender> notificator,
      Payable paymentProcessor) {
    this.logger = Objects.requireNonNull(logger, "Logger must not be null");
    this.notificator = Objects.requireNonNull(notificator, "Notificator must not be null");
    this.paymentProcessor =
        Objects.requireNonNull(paymentProcessor, "Payment processor must not be null");
  }

  public void processTransaction(Product product, String orderId) {
    double price = product.getPrice();
    String message = String.format("Order processed, price %.2f, order ID %s%n", price, orderId);
    paymentProcessor().pay(price);
    logger.ifPresent(l -> l.log(message));
    notificator.ifPresent(n -> n.sendNotification(message));
  }
}
