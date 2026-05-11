package com.shefani;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
  private static final Scanner scanner = new Scanner(System.in);

  static void main(String[] args) {
    List<String> groceries = new ArrayList<>();

    while (true) {
      printActions();
      System.out.print("Enter your choice: ");

      try {
        int choice = scanner.nextInt();
        scanner.nextLine();
        if (choice == 0) break;

        switch (choice) {
          case 1 -> addItems(groceries, scanner);
          case 2 -> removeItems(groceries, scanner);
          default -> System.out.println("Unsupported action");
        }

        groceries.sort(Comparator.naturalOrder());
        System.out.println("Groceries: " + groceries);
      } catch (InputMismatchException e) {
        System.out.println("Invalid input: " + scanner.next());
      }
    }

    scanner.close();
  }

  private static void addItems(List<String> groceryList, Scanner scanner) {
    System.out.print("Enter your items: ");
    String items = scanner.nextLine();
    String[] itemsList = items.trim().split(", *");

    for (String i : itemsList) {
      if (!groceryList.contains(i)) {
        groceryList.add(i);
      }
    }
  }

  private static void removeItems(List<String> groceryList, Scanner scanner) {
    System.out.print("Enter your items: ");
    String items = scanner.nextLine();
    String[] itemsList = items.trim().split(", *");
    groceryList.removeAll(List.of(itemsList));
  }

  private static void printActions() {
    System.out.println(
        """
            Available actions:

            0 - to shutdown
            1 - to add item(s) to list (comma delimited list)
            2 - to remove any items (comma delimited list)
            """);
  }
}
