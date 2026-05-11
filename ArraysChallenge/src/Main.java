import java.util.Arrays;
import java.util.Random;

public class Main {

  static void main(String[] args) {

    int[] array1 = getRandomArray(10);
    System.out.println(Arrays.toString(array1));

    arraySort(array1);

    System.out.println(Arrays.toString(array1));
  }

  private static int[] getRandomArray(int len) {
    Random random = new Random();
    int[] newInt = new int[len];
    for (int i = 0; i < len; i++) {
      newInt[i] = random.nextInt(100);
    }

    return newInt;
  }

  private static int[] arraySort(int[] array) {

    boolean flag = true;
    while (flag) {
      flag = false;
      for (int i = 0; i < array.length - 1; i++) {
        if (array[i] < array[i + 1]) {
          int temp = array[i];
          array[i] = array[i + 1];
          array[i + 1] = temp;
          flag = true;
        }
      }
    }

    return array;
  }
}
