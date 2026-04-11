import java.util.Arrays;

public class InvertArray {

  static void main() {
    int[] arr1 = {3, 6, 9, 12};
    //    System.out.println(Arrays.toString(compute(arr1)));
    System.out.println(Arrays.toString(compute2(arr1)));
  }

  private static int[] compute(int[] arr) {
    int left = 0;
    int right = arr.length - 1;

    while (left < right) {
      int temp = arr[left];
      arr[left] = arr[right];
      arr[right] = temp;
      left++;
      right--;
    }

    return arr;
  }

  private static int[] compute2(int[] arr) {
    int middleIndex = (arr.length / 2) - 1;
    int maxIndex = arr.length - 1;

    for (int i = 0; i <= middleIndex; i++) {
      int temp = arr[i];
      arr[i] = arr[maxIndex - i];
      arr[maxIndex - i] = temp;
    }

    return arr;
  }
}
