package com.shefani;

import com.shefani.domain.Employee;
import com.shefani.domain.Employee.EmployeeComparator;
import com.shefani.domain.StoreEmployee;
import java.util.ArrayList;
import java.util.List;

public class Main {

  static void main(String[] args) {

    List<Employee> employees =
        new ArrayList<>(
            List.of(
                new Employee(10001, "Ralph", 2015),
                new Employee(10005, "Carole", 2021),
                new Employee(10022, "Jane", 2013),
                new Employee(13124, "Laura", 2020),
                new Employee(10050, "Jim", 2018)));

    //    var comparator = new EmployeeComparator<>();
    //    employees.sort(comparator);
    employees.sort(new EmployeeComparator<>("yearStarted").reversed());

    for (Employee e : employees) {
      System.out.println(e);
    }

    System.out.println("Store Members");
    List<StoreEmployee> storeEmployees =
        new ArrayList<>(
            List.of(
                new StoreEmployee(10015, "Meg", 2019, "Target"),
                new StoreEmployee(10515, "Joe", 2021, "Walmart"),
                new StoreEmployee(10564, "Tom", 2020, "Macys"),
                new StoreEmployee(10584, "Marty", 2020, "Walmart"),
                new StoreEmployee(10322, "Bud", 2016, "Target")));

    var comparator = new StoreEmployee().new StoreComparator<>();
    storeEmployees.sort(comparator);

    for (StoreEmployee e : storeEmployees) {
      System.out.println(e);
    }

    System.out.println("With piglatin names");
    addPigLatinName(storeEmployees);
  }

  public static void addPigLatinName(List<? extends StoreEmployee> list) {
    String lastName = "Piggy";

    class DecoratedEmployee extends StoreEmployee implements Comparable<DecoratedEmployee> {

      private final String pigLatinName;
      private final Employee originalInstance;

      public DecoratedEmployee(String pigLatinName, Employee originalInstance) {
        this.pigLatinName = pigLatinName + " " + lastName;
        this.originalInstance = originalInstance;
      }

      @Override
      public String toString() {
        return originalInstance.toString() + " " + pigLatinName;
      }

      @Override
      public int compareTo(DecoratedEmployee o) {
        return pigLatinName.compareTo(o.pigLatinName);
      }
    }

    List<DecoratedEmployee> newList = new ArrayList<>();
    for (var e : list) {
      String name = e.getName();
      String pigLatin = name.substring(1) + name.charAt(0) + "ay";
      newList.add(new DecoratedEmployee(pigLatin, e));
    }

    newList.sort(null);
    for (var dE : newList) {
      System.out.println(dE.originalInstance.getName() + " " + dE.pigLatinName);
    }
  }
}
