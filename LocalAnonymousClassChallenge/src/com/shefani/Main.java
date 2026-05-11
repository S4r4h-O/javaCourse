package com.shefani;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {

  static void main(String[] args) {

    List<Employee> employees =
        new ArrayList<>(
            List.of(
                new Employee("John", "M.", LocalDate.of(2020, 5, 24)),
                new Employee("Mary", "Jane", LocalDate.of(2021, 6, 12)),
                new Employee("Pope", "Leo", LocalDate.of(2024, 3, 6)),
                new Employee("Mary", "Jane", LocalDate.of(2021, 9, 30))));

    printOrderedList(employees, "name");
    System.out.println("-".repeat(30));
    printOrderedList(employees, "");
  }

  public static void printOrderedList(List<Employee> employees, String sortField) {
    int currentYear = LocalDate.now().getYear();

    class MyEmployee {

      final Employee employee;
      final int yearsWorked;
      final String fullName;

      public MyEmployee(Employee employee) {
        this.employee = employee;
        this.yearsWorked = currentYear - employee.hireDate().getYear();
        this.fullName = String.join(" ", employee.firstName(), employee.lastName());
      }

      @Override
      public String toString() {
        return "%s has been an employee for %d years".formatted(fullName, yearsWorked);
      }
    }

    List<MyEmployee> list = new ArrayList<>();
    for (Employee employee : employees) {
      list.add(new MyEmployee(employee));
    }

    var comparator =
        new Comparator<MyEmployee>() {
          @Override
          public int compare(MyEmployee o1, MyEmployee o2) {
            if (sortField.equalsIgnoreCase("name")) {
              return o1.fullName.compareTo(o2.fullName);
            }
            return o1.yearsWorked - o2.yearsWorked;
          }
        };

    list.sort(comparator);

    for (MyEmployee myEmployee : list) {
      System.out.println(myEmployee);
    }
  }
}
