import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class Worker {

  protected static final DateTimeFormatter dateTimeFormatter =
      DateTimeFormatter.ofPattern("dd-MM-yyyy");
  protected static final Calendar calendar = new GregorianCalendar();
  private final String name;
  private final LocalDate birthDate;
  private LocalDate endDate;

  public Worker(String name, LocalDate birthDate) {
    this.name = name;
    this.birthDate = birthDate;
  }

  public String getName() {
    return name;
  }

  public LocalDate getBirthDate() {
    return birthDate;
  }

  public LocalDate getEndDate() {
    return endDate;
  }

  public int getAge() {
    return calendar.get(Calendar.YEAR) - birthDate.getYear();
  }

  public double collectPay() {
    return 0.0;
  }

  public void terminate(LocalDate endDate) {
    this.endDate = endDate;
  }

  @Override
  public String toString() {
    return "Worker{"
        + "name='"
        + name
        + '\''
        + ", birthDate="
        + birthDate
        + ", endDate="
        + endDate
        + '}';
  }
}
