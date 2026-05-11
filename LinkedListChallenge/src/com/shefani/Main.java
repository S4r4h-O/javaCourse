package com.shefani;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

record Town(String name, int distanceFromSydney) {

  @Override
  public String toString() {
    return "%s (%d)".formatted(name, distanceFromSydney);
  }
}

public class Main {
  private static final Scanner scanner = new Scanner(System.in);

  static void main(String[] args) {

    LinkedList<Town> towns =
        new LinkedList<>(
            List.of(
                new Town("Sydney", 0),
                new Town("Adelaide", 1374),
                new Town("Alice Springs", 2771),
                new Town("Brisbane", 917),
                new Town("Darwin", 3972),
                new Town("Melbourne", 877),
                new Town("Perth", 3923)));
    towns.sort(Comparator.comparing(Town::distanceFromSydney));

    var iterator = towns.listIterator();
    boolean forward = true;
    while (true) {
      if (!iterator.hasPrevious()) {
        System.out.println("Originating: " + iterator.next());
        forward = true;
      }
      if (!iterator.hasNext()) {
        System.out.println("Final: " + iterator.previous());
        forward = false;
      }
      printOptions();
      System.out.print("Enter your option: ");
      String option = scanner.next();

      if (option.equalsIgnoreCase("q")) break;

      switch (option.toUpperCase()) {
        case "F", "FORWARD" -> {
          if (!forward) {
            forward = true;
            if (iterator.hasNext()) {
              iterator.next();
            }
          }
          if (iterator.hasNext()) System.out.println(iterator.next());
        }
        case "B", "BACKWARD" -> {
          if (forward) {
            forward = false;
            if (iterator.hasPrevious()) {
              iterator.previous();
            }
          }
          if (iterator.hasPrevious()) System.out.println(iterator.previous());
        }
        case "L", "LIST" -> System.out.println(towns);
        case "M", "MENU" -> printOptions();
        default -> System.out.println("Action not supported");
      }
    }

    scanner.close();
  }

  private static void printOptions() {
    System.out.println(
        """
        Available actions (select word or letter):
        (F)orward
        (B)ackward
        (L)ist Places
        (M)enu
        (Q)uit
        """);
  }
}
