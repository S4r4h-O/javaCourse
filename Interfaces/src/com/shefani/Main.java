package com.shefani;

public class Main {

  static void main(String[] args) {

    Bird bird = new Bird();
    Animal animal = bird;
    FlightEnabled flier = bird;
    Trackable tracked = bird;

    animal.move();

    //    flier.takeOff();
    //    flier.fly();
    //    tracked.track();
    //    flier.land();
    inFlight(flier);
    inFlight(new Jet());
    Trackable truck = new Truck();
    truck.track();

    double kmsTraveled = 100;
    double milesTraveled = kmsTraveled * FlightEnabled.KM_TO_MILES;
  }

  private static void inFlight(FlightEnabled flier) {
    flier.takeOff();
    flier.fly();
    if (flier instanceof Trackable tracked) {
      tracked.track();
    }
    flier.land();
  }
}
