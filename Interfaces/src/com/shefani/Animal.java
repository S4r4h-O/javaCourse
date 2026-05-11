package com.shefani;

enum FlightStages implements Trackable {
  GROUNDED,
  LAUNCH,
  CRUISE,
  DATA_COLLECTION;

  @Override
  public void track() {
    if (this != GROUNDED) {
      System.out.println("Monitoring " + this);
    }
  }

  public FlightStages getNextStage() {
    var allStages = values();
    return allStages[(ordinal() + 1) % allStages.length];
  }

  public FlightStages getPreviousStage() {
    var allStages = values();
    return allStages[((ordinal() - 1) + allStages.length) % allStages.length];
  }
}

interface OrbitEarth extends FlightEnabled {

  private static void log(String description) {
    var today = new java.util.Date();
    System.out.println(today + ": " + description);
  }

  @Override
  default FlightStages transition(FlightStages stage) {
    FlightStages nextStage = FlightEnabled.super.transition(stage);
    logStage(stage, "Beginning transition to " + nextStage);
    return nextStage;
  }

  private void logStage(FlightStages stage, String description) {
    description = stage + ": " + description;
    log(description);
  }

  void achieveOrbit();
}

interface FlightEnabled {
  double MILES_TO_KM = 1.60934;
  double KM_TO_MILES = 0.621371;

  void takeOff();

  void land();

  void fly();

  default FlightStages transition(FlightStages stage) {
    FlightStages nextStage = stage.getNextStage();
    System.out.printf("Transitioning from %s to %s", stage, nextStage);
    return nextStage;
  }
}

interface Trackable {

  void track();
}

record DragonFly(String name, String type) implements FlightEnabled {

  @Override
  public void takeOff() {}

  @Override
  public void land() {}

  @Override
  public void fly() {}
}

class Satellite implements OrbitEarth {
  FlightStages stage = FlightStages.GROUNDED;

  @Override
  public void achieveOrbit() {
    System.out.println("Orbit achieved!");
  }

  @Override
  public void takeOff() {
    transition("Taking off");
  }

  @Override
  public void land() {
    transition("Landing");
  }

  @Override
  public void fly() {
    achieveOrbit();
    transition("Data collections while orbiting");
  }

  public void transition(String description) {
    System.out.println(description);
    stage = transition(stage);
    stage.track();
  }
}

public abstract class Animal {

  public abstract void move();
}
