package com.shefani.office;

import java.util.Objects;

public class Printer {

  private final String brand;
  private final String name;
  private final String id;
  private final String department;

  public Printer(String brand, String name, String id, String department) {
    this.brand = Objects.requireNonNull(brand, "Printer must have a brand");
    this.name = Objects.requireNonNull(name, "Printer must have a name");
    this.id = Objects.requireNonNull(id, "Printer must have an id");
    this.department = Objects.requireNonNull(department, "Printer must belong to a department");
  }

  public String getBrand() {
    return brand;
  }

  public String getName() {
    return name;
  }

  public String getId() {
    return id;
  }

  public String getDepartment() {
    return department;
  }
}

class SimplePrinter extends Printer implements Printable {

  public SimplePrinter(String brand, String name, String id, String department) {
    super(brand, name, id, department);
  }

  @Override
  public void print(String document) {
    System.out.println("Printing " + document);
  }
}

class MultifunctionPrinter extends Printer implements Printable, Scannable, Faxable, Photocopiable {

  public MultifunctionPrinter(String brand, String name, String id, String department) {
    super(brand, name, id, department);
  }

  @Override
  public void sendFax(String document) {
    System.out.println("Sending fax " + document);
  }

  @Override
  public void photocopy(String document) {
    System.out.println("Making a copy of " + document);
  }

  @Override
  public void print(String document) {
    System.out.println("Printing " + document);
  }

  @Override
  public void scan(String document) {
    System.out.println("Scanning " + document);
  }
}
