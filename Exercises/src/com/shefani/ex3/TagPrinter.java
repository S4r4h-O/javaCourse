package com.shefani.ex3;

public class TagPrinter extends Device implements Printable {

  @Override
  public void turnOn() {
    System.out.println("ABC");
  }

  @Override
  public void turnOff() {
    System.out.println("DEF");
  }

  @Override
  public void print(String content) {
    System.out.println("Printing " + content + " \n...");
  }
}
