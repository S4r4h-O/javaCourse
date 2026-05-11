package com.shefani;

import java.util.Arrays;

public class Line extends Place implements Mappable {
  protected double[][] coordinates;

  public Line(String name, double[][] coordinates) {
    super(name, "Line");
    this.coordinates = coordinates;
  }

  @Override
  public void render() {
    System.out.printf("%s as %s (%s)%n", name, type, Arrays.deepToString(coordinates));
  }
}
