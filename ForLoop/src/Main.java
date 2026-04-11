public class Main {

  static void main(String[] args) {

    for (double rate = 2.0; rate <= 5.0; rate++) {
      double interestAmount = calculateInterest(1000, rate);
      System.out.printf("10.000 at %.2f%% interest = %.4f%n", rate, interestAmount);
    }

    for (double i = 7.5; i <= 10; i += 0.25) {
      double interestAmount = calculateInterest(100.00, i);
      if (interestAmount > 8.5) {
        break;
      }
      System.out.printf("$100.00 at %.2f%% interest = %.4f%n", i, interestAmount);
    }
  }

  public static double calculateInterest(double amount, double interestRate) {
    return (amount * (interestRate / 100));
  }
}
