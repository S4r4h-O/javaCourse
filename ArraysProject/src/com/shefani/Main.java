package com.shefani;

import java.util.Arrays;

public class Main {

  static void main(String[] args) {
    int[] myIntArray = new int[10];
    myIntArray[5] = 50;

    double[] myDoubleArray = new double[10];
    myDoubleArray[2] = 3.5;
    System.out.println(myDoubleArray[2]);

    int[] firstTen = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    System.out.println("first = " + firstTen[0]);
    int arrayLength = firstTen.length;
    System.out.println("length of array = " + arrayLength);
    System.out.println("last = " + firstTen[arrayLength - 1]);

    int[] newArray;
    newArray = new int[] {5, 4, 3, 2, 1};
    newArray = new int[5];
    for (int i = 0; i < newArray.length; i++) {
      newArray[i] = newArray.length - 1;
    }
    for (int i = 0; i < newArray.length; i++) {
      System.out.print(newArray[i] + " ");
    }
    System.out.println();
    for (int i : newArray) {
      System.out.print(i + " ");
    }
    System.out.println(Arrays.toString(newArray));
    Object object = newArray;
    if (object instanceof int[]) {
      System.out.println("object is really an int array");
    }

    Object[] objects = new Object[3];
    objects[0] = "Hello";
    objects[1] = new StringBuilder("World");
    objects[2] = newArray;
  }
}
