public class BinarySearch {

  static void main(String[] args) {

    int[] ints = {0, 1, 3, 5, 6, 7, 8, 10, 23, 45};
    System.out.println(compute(ints, 8));
  }

  public static int compute(int[] arr, long numberToFind) {
    if (numberToFind > Integer.MAX_VALUE) {
      throw new IllegalArgumentException("Values can't be greater than Integer.MAX_VALUE");
    }
    int low = 0;
    int high = arr.length - 1;

    while (low <= high) {
      int middlePosition = low + (low - high) / 2;
      int middleNumber = arr[middlePosition];

      if (numberToFind == middleNumber) {
        return middlePosition;
      }

      if (numberToFind < middleNumber) {
        high = middlePosition - 1;
      } else {
        low = middlePosition + 1;
      }
    }

    return -1;
  }
}
