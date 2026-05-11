package com.shefani;

import java.util.Arrays;

public class Main {

  static void main(String[] args) {

    int[] array = {10, 6, 5, 3, 19, 2};
    System.out.println(findMin(array));

    int[] array2 = {1, 2, 3, 4, 5};
    int[] array3 = {1, 2, 3, 4, 5, 6};
    System.out.println(Arrays.toString(reverseArray(array2)));
    System.out.println(Arrays.toString(reverseArray(array3)));
  }

  private static int[] readInteger(String numbers) {
    String[] numArray = numbers.split(",");
    return Arrays.stream(numArray).mapToInt(Integer::parseInt).toArray();
  }

  private static int findMin(int[] array) {
    int min = array[0];
    for (int i = 0; i < array.length; i++) {
      if (array[i] < min) {
        min = array[i];
      }
    }
    return min;
  }

  private static int[] reverseArray(int[] array) {
    int[] newArray = Arrays.copyOf(array, array.length);
    int low = 0;
    int high = array.length - 1;

    while (low < high) {
      int temp = newArray[low];
      newArray[low] = newArray[high];
      newArray[high] = temp;
      low++;
      high--;
    }

    return newArray;
  }
}
