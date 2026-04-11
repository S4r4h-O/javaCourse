import java.time.LocalDate;

public class Employee extends Worker {

  private static int employeeNo = 1;
  private final long employeeId;
  private final LocalDate hireDate;

  public Employee(String name, LocalDate birthDate, LocalDate hireDate) {
    super(name, birthDate);
    this.employeeId = Employee.employeeNo++;
    this.hireDate = hireDate;
  }

  @Override
  public String toString() {
    return "Employee{"
        + "employeeId="
        + employeeId
        + ", hireDate="
        + hireDate
        + "} "
        + super.toString();
  }
}
