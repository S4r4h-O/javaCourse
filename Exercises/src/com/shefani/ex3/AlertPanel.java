package com.shefani.ex3;

public class AlertPanel extends Device implements Alertable {

  @Override
  public void alert(String message) {
    System.out.println("Alerting ABCDEF");
  }

  @Override
  public void turnOn() {
    System.out.println("ABC");
  }

  @Override
  public void turnOff() {
    System.out.println("DEF");
  }
}
