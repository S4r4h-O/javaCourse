package com.shefani.ex2.solution;

public abstract class GeometricShape {

  public abstract double getArea();

  public abstract double getPerimeter();

  public final double requireValidDimension(double d) {
    if (d <= 0) {
      throw new IllegalArgumentException("Dimensions can not be equal or less than 0");
    }
    return d;
  }
}
