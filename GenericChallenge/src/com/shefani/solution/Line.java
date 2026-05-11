package com.shefani.solution;

import java.util.Arrays;

public abstract class Line implements Mappable {

  private final double[][] locations;

  public Line(String... locations) {
    this.locations = parseLocations(locations);
  }

  private double[][] parseLocations(String[] locations) {
    var loc = new double[locations.length][];
    for (int i = 0; i < locations.length; i++) {
      loc[i] = Mappable.stringToLatLon(locations[i]);
    }

    return loc;
  }

  @Override
  public void render() {
    System.out.printf("Render %s as POINT (%s)", this, locations());
  }

  private String locations() {
    return Arrays.deepToString(locations);
  }
}
