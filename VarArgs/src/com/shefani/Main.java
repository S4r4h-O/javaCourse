package com.shefani;

public class Main {

  static void main(String[] args) {

    String[] splitStrings = "Hello World again".split(" ");
    printText(splitStrings);

    System.out.println("-".repeat(30));
    printText("Hello");

    System.out.println("-".repeat(30));
    printText("Hello", "World", "again");

    System.out.println("-".repeat(30));
    printText();

    String[] sArray = {"first", "second", "third", "fourth", "fifth"};
    System.out.println(String.join(",", sArray));
  }

  private static void printText(String... textList) {
    for (String t : textList) {
      System.out.println(t);
    }
  }
}
