package com.shefani;

import java.util.Random;

public class Main {

  static void main(String[] args) {
    DayOfTheWeek weekDay = DayOfTheWeek.SAT;
    System.out.println(weekDay);

    for (int i = 0; i < 10; i++) {
      weekDay = getRandomDay();
      System.out.printf("Name is %s, Ordinal value = %d%n", weekDay.name(), weekDay.ordinal());

      if (weekDay == DayOfTheWeek.FRI) {
        System.out.println("Found a Friday");
      }
    }

    for (Topping topping : Topping.values()) {
      System.out.println(topping.name() + " : " + topping.getPrice());
    }
  }

  public static DayOfTheWeek getRandomDay() {
    int randomInt = new Random().nextInt(7);
    var allDays = DayOfTheWeek.values();
    return allDays[randomInt];
  }
}
