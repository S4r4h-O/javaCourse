package com.shefani.model;

import com.shefani.util.QueryItem;
import java.util.Random;

public class Student implements QueryItem {

  private static final String[] firstNames = {"Ann", "Bill", "Cathy", "John", "Tim"};
  private static final String[] courses = {"C++", "Java", "Python"};
  protected static Random random = new Random();
  private final String name;
  private final String course;
  private final int yearStarted;

  public Student() {
    int lastNameIndex = random.nextInt(65, 91);
    this.name = firstNames[random.nextInt(5)] + " " + (char) lastNameIndex;
    this.course = courses[random.nextInt(3)];
    this.yearStarted = random.nextInt(2018, 2023);
  }

  public int getYearStarted() {
    return yearStarted;
  }

  @Override
  public String toString() {
    return "%-15s %-15s %d".formatted(name, course, yearStarted);
  }

  @Override
  public boolean matchFiledValue(String fieldName, String value) {
    String fName = fieldName.toUpperCase();
    return switch (fName) {
      case "NAME" -> name.equalsIgnoreCase(value);
      case "COURSE" -> course.equalsIgnoreCase(value);
      case "YEARSTARTED" -> yearStarted == (Integer.parseInt(value));
      default -> false;
    };
  }
}
