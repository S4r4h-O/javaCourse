import java.util.Scanner;

public class Main {

  static void main(String[] args) {

    int currentYear = 2026;

    try {
      System.out.println(getInputFromConsole(currentYear));
    } catch (NullPointerException e) {
      System.out.println(getInputFromScanner(currentYear));
    }
  }

  public static String getInputFromConsole(int currentYear) {
    String name = System.console().readLine("Hi, what's your name? ");
    System.out.printf("Hi %s, thanks!", name);

    String dateOfBirth = System.console().readLine("What year were you born? ");
    int age = currentYear - Integer.parseInt(dateOfBirth);

    return String.format("So you are %d years old", age);
  }

  public static String getInputFromScanner(int currentYear) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Hi, what's your name? ");
    String name = scanner.nextLine();

    System.out.printf("Hi %s, thanks!%n", name);

    System.out.println("What year were you born? ");

    boolean validDOB = false;
    int age = 0;

    do {
      System.out.printf(
          "Enter a year of birth >= %d and <= %d%n", (currentYear - 125), currentYear);

      try {
        age = checkData(currentYear, scanner.nextLine());
        validDOB = age >= 0;
      } catch (NumberFormatException e) {
        System.out.println("Characters not allowed!");
      }
    } while (!validDOB);

    return String.format("So you are %d years old", age);
  }

  public static int checkData(int currentYear, String dateOfBirth) {

    int dob = Integer.parseInt(dateOfBirth);
    int minimumYear = currentYear - 125;

    if ((dob < minimumYear) || (dob > currentYear)) {
      return -1;
    }

    return currentYear - dob;
  }
}
