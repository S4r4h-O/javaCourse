public class Main {

  static void main(String[] args) {

    int i = 4;
    int totalEven = 0;
    int totalOdd = 0;
    while (i <= 20) {
      i++;
      if (!isEvenNumber(i)) {
        totalOdd++;
        continue;
      }
      System.out.println(i);
      totalEven++;

      if (totalEven == 5) {
        break;
      }
    }

    System.out.printf("Total of even numbers = %d%n", totalEven);
    System.out.printf("Total of odd numbers = %d%n", totalOdd);
  }

  public static boolean isEvenNumber(int n) {
    return n % 2 == 0;
  }
}
