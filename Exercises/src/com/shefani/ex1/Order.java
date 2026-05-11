package com.shefani.ex1;

import java.util.Objects;

public class Order {

  // Not much stuff just to simplify
  private final String id;
  private final double totalPrice;
  private Discountable discount;

  public Order(String id, double totalPrice, Discountable discount) {
    this.discount = Objects.requireNonNull(discount, "Discount must not be null");
    this.id = id;
    this.totalPrice = totalPrice;
  }

  public String getId() {
    return id;
  }

  public Discountable getDiscount() {
    return discount;
  }

  public void setDiscount(Discountable discount) {
    this.discount = discount;
  }

  public double getTotalPrice() {
    return totalPrice;
  }

  public double getTotalPriceWithDiscount() {
    return this.discount.applyDiscount(totalPrice);
  }
}
