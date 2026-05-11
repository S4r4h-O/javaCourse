package com.shefani;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Customer {

  private final List<Double> transactions;
  private String name;

  public Customer(String name) {
    this.name = Objects.requireNonNull(name, "Name can't be null");
    this.transactions = new ArrayList<>();
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public List<Double> getTransactions() {
    return transactions;
  }

  public void creditTransaction(double amount) {
    transactions.add(amount);
  }

  public void debitTransaction(double amount) {
    transactions.add(-amount);
  }
}
