package com.shefani.ex1;

public class NoDiscount implements Discountable {

  @Override
  public double applyDiscount(double originalValue) {
    return originalValue;
  }
}
