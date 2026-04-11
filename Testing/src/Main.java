import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;

public class Main {

  private static Scanner sc;

  static void main(String[] args) {

    System.out.println(linearEquation(3, 9));
    System.out.println(timeToFillTank(5, 45.8));
  }

  private static double calculateAverage(double... grades) {
    Objects.requireNonNull(grades);
    return Arrays.stream(grades).average().orElse(0.0);
  }

  private static double linearEquation(double a, double b) {
    if (a == 0) {
      throw new ArithmeticException("Can't divide by 0!");
    }

    if (Math.signum(b) == -1.0) {
      b = Math.abs(b);
      return b / a;
    }

    return -b / a;
  }

  public static double timeToFillTank(double capacity, double flowRate) {
    // Water capacity in L, Flow rate L/min
    if (capacity <= 0 || flowRate <= 0) {
      throw new ArithmeticException("Capacity cannot be 0 or can't divide by 0.");
    }
    return capacity / flowRate;
  }

  public static double volumeOfCylinder(double baseRadius, double height) {
    if (baseRadius <= 0 || height <= 0) {
      throw new ArithmeticException("Radius and height cannot be 0.");
    }
    return Math.PI * Math.pow(baseRadius, 2) * height;
  }

  public static double volumeOfCircle(double circleRadius) {
    if (circleRadius <= 0) {
      throw new ArithmeticException("Radius cannot be less than or equal 0.");
    }

    return Math.PI * Math.pow(circleRadius, 2);
  }
}
