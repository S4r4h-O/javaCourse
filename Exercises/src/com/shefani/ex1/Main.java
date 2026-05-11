package com.shefani.ex1;

public class Main {

  static void main(String[] args) {
    Order order1 = new Order("123456", 90.56, new NoDiscount());
    System.out.println(order1.getTotalPriceWithDiscount());
  }
}
