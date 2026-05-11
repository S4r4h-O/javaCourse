package com.shefani;

import java.util.List;

public class Main {

  static void main(String[] args) {

    var customers =
        List.of(
            new Customer("Zeca"),
            new Customer("Pagodinho"),
            new Customer("Maria"),
            new Customer("João"));
    Customer testCustomer = new Customer("Test");
    Customer john = new Customer("John");

    Bank bank = new Bank("My Bank");

    for (var customer : customers) {
      bank.addCustomer(customer);
    }

    bank.addCustomer(testCustomer);
    bank.addCustomer(testCustomer);
  }
}
