public class Main {

  static void main(String[] args) {

    int count = 0;
    for (int i = 10; count < 3 && i <= 50; i++) {
      if (isPrime(i)) {
        System.out.printf("Number %d is a prime number%n", i);
        count++;
      }
    }
  }

  public static boolean isPrime(int wholeNumber) {

    if (wholeNumber <= 2) {
      return (wholeNumber == 2);
    }

    // https://www.geeksforgeeks.org/dsa/check-for-prime-number/
    for (int divisor = 2; divisor * divisor < wholeNumber; divisor++) {
      if (wholeNumber % divisor == 0) {
        return false;
      }
    }

    return true;
  }
}
