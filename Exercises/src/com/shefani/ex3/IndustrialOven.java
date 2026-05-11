package com.shefani.ex3;

public class IndustrialOven extends Device {
  private double temperature;

  @Override
  public void turnOn() {
    System.out.println("ABC");
  }

  @Override
  public void turnOff() {
    System.out.println("DEF");
  }

  public double getTemperature() {
    return temperature;
  }

  public void adjustTemperature(double newTemp) {
    this.temperature = newTemp;
  }
}
