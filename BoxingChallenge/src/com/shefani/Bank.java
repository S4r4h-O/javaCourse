package com.shefani;

import java.util.ArrayList;
import java.util.List;

public class Bank {

  private final String name;
  private final List<Customer> customers = new ArrayList<>();

  public Bank(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public void addCustomer(Customer customer) {
    if (!this.customers.contains(customer)) {
      this.customers.add(customer);
      return;
    }
    System.out.printf("Customer (%s) already a client", customer.getName());
  }

  public void addCustomerDebit(String customerName, Double amount) {
    Customer customer = getCustomer(customerName);
    if (customer != null) {
      customer.debitTransaction(amount);
      System.out.printf("%.2f debit added to %s's account", amount, customer.getName());
      return;
    }
    System.out.println("Not a customer!");
  }

  public void addCustomerCredit(String customerName, double amount) {
    Customer customer = getCustomer(customerName);
    if (customer != null) {
      customer.creditTransaction(amount);
      System.out.printf("%.2f credit added to %s's account", amount, customer.getName());
      return;
    }
    System.out.println("Not a customer!");
  }

  @Override
  public String toString() {
    return this.name;
  }

  public List<Customer> getCustomers() {
    return customers;
  }

  public Customer getCustomer(String customerName) {
    for (var customer : this.customers) {
      if (customer.getName().equalsIgnoreCase(customerName)) {
        return customer;
      }
    }
    System.out.printf("Customer (%s) wasn't found%n", customerName);
    return null;
  }
}
