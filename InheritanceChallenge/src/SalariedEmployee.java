import java.time.LocalDate;

public class SalariedEmployee extends Employee {

  private final double annualSalary;
  private boolean isRetired;

  public SalariedEmployee(
      String name, LocalDate birthDate, LocalDate hireDate, double annualSalary) {
    super(name, birthDate, hireDate);
    this.annualSalary = annualSalary;
  }

  public void retire(LocalDate endDate) {
    terminate(endDate);
    this.isRetired = true;
  }

  @Override
  public double collectPay() {
    double paycheck = annualSalary / 26;
    return (isRetired) ? 0.9 * paycheck : paycheck;
  }
}
