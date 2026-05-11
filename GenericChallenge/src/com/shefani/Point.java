package com.shefani;

import java.util.Arrays;

public class Point extends Place implements Mappable {
  protected double[] coordinates;

  public Point(String name, double[] coordinates) {
    super(name, "Point");
    this.coordinates = requireValidCoord(coordinates);
  }

  private static double[] requireValidCoord(double[] coordinates) {
    if (coordinates.length != 2) {
      throw new IllegalArgumentException("Coordinates length can't be less or greater than 2");
    }
    return coordinates;
  }

  @Override
  public void render() {
    System.out.printf("%s as %s (%s)%n", name, type, Arrays.toString(coordinates));
  }
}
