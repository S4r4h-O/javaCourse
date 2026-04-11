package com.shefani.reports;

import java.time.LocalDate;
import java.util.Objects;

public class Report {
  private final String id;
  private final LocalDate date;
  private final LocalDate updatedDate;
  private final Formatter formatter;

  public Report(String id, LocalDate date, LocalDate updatedDate, Formatter formatter) {
    this.id = Objects.requireNonNull(id, "ID can't be null");
    this.date = Objects.requireNonNull(date, "Date can't be null");
    this.updatedDate = updatedDate;
    this.formatter = Objects.requireNonNull(formatter, "Formatter can't be null");
  }

  public String getId() {
    return id;
  }

  public LocalDate getDate() {
    return date;
  }

  public LocalDate getUpdatedDate() {
    return updatedDate;
  }

  public void generate() {
    this.formatter.formatDocument();
  }
}

class HTMLFormatter implements Formatter {

  @Override
  public void formatDocument() {
    // Do html stuff
    System.out.println("Doing html stuff");
  }
}

class TextFormatter implements Formatter {

  @Override
  public void formatDocument() {
    // Do text stuff
    System.out.println("Doing text stuff");
  }
}

class EmployeeReport extends Report {

  private final String employeeId;

  public EmployeeReport(String id, LocalDate updatedDate, String employeeId, Formatter formatter) {
    this(id, LocalDate.now(), updatedDate, employeeId, formatter);
  }

  public EmployeeReport(
      String id, LocalDate date, LocalDate updatedDate, String employeeId, Formatter formatter) {
    super(id, date, updatedDate, formatter);
    this.employeeId = employeeId;
  }

  public String getEmployeeId() {
    return employeeId;
  }
}

class DepartmentReport extends Report {

  private final String departmentId;

  public DepartmentReport(
      String id, LocalDate updatedDate, String departmentId, Formatter formatter) {
    this(id, LocalDate.now(), updatedDate, departmentId, formatter);
  }

  public DepartmentReport(
      String id, LocalDate date, LocalDate updatedDate, String departmentId, Formatter formatter) {
    super(id, date, updatedDate, formatter);
    this.departmentId = departmentId;
  }

  public String getDepartmentId() {
    return departmentId;
  }
}
