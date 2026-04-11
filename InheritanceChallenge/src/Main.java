import java.time.LocalDate;

public class Main {

  static void main(String[] args) {

    Employee sarah = new Employee("Sarah", LocalDate.of(2000, 1, 1), LocalDate.of(2001, 2, 3));
    doEmployeeStuff(sarah);

    Employee joe = new Employee("Joe", LocalDate.of(1990, 11, 11), LocalDate.of(2020, 3, 3));
    doEmployeeStuff(joe);

    var john =
        new SalariedEmployee("John", LocalDate.of(1990, 11, 11), LocalDate.of(2010, 10, 10), 35000);
    doEmployeeStuff(john);
    john.retire(LocalDate.of(2023, 10, 10));
    System.out.printf("%s's pension check = $%.2f%n", john.getName(), john.collectPay());

    var mary = new HourlyEmployee("Mary", LocalDate.of(1970, 5, 5), LocalDate.of(2021, 3, 3), 15);
    doEmployeeStuff(mary);
    System.out.printf("%s's Holiday Pay = $%.2f%n", mary.getName(), mary.getDoublePay());

    Rectangle rectangle = new Rectangle();
    System.out.println(rectangle.getHeight());
  }

  private static void doEmployeeStuff(Employee employee) {
    System.out.println(employee);
    System.out.println(employee.getAge());
    System.out.printf("%s's paycheck is = $%.2f%n", employee.getName(), employee.collectPay());
    System.out.println("-".repeat(15));
  }
}
