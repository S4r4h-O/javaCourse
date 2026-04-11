import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

  static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    int min = 0;
    int max = 0;
    int loopCount = 0;

    while (true) {
      try {
        System.out.println("Enter your number: ");
        //        int current = scanner.nextInt();
        //        if (current < min) {
        //          min = current;
        //        } else if (current < max) {
        //          min = current;
        //        } else {
        //          max = current;
        //        }
        int validNum = scanner.nextInt();
        if (loopCount == 0 || validNum < min) {
          min = validNum;
        }
        if (loopCount == 0 || validNum > max) {
          max = validNum;
        }
        loopCount++;

      } catch (InputMismatchException e) {
        System.out.println("Invalid number or input");
        break;
      }
    }
    if (loopCount > 0) {
      System.out.printf("Max value is (%d), min value is (%d)%n", max, min);
    } else {
      System.out.println("No valid data entered");
    }
  }
}
