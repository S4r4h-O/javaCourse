package com.shefani.geometry;

abstract class GeometricShape {

  private final double width;
  private final double length;

  public GeometricShape() {
    this(0, 0);
  }

  public GeometricShape(double width, double length) {
    this.width = validateDimension(width);
    this.length = validateDimension(length);
  }

  public double getWidth() {
    return width;
  }

  public double getLength() {
    return length;
  }

  private double validateDimension(double dimension) {
    if (dimension < 0) {
      throw new IllegalArgumentException("Dimensions can't be less than 0.");
    }
    return dimension;
  }

  abstract double getArea();
}

class Rectangle extends GeometricShape {

  public Rectangle() {
    this(0, 0);
  }

  public Rectangle(double width, double length) {
    super(width, length);
  }

  @Override
  double getArea() {
    return getWidth() * getLength();
  }
}

class Square extends GeometricShape {

  public Square() {
    this(0);
  }

  public Square(double width) {
    super(width, width);
  }

  @Override
  double getArea() {
    return getWidth() * getWidth();
  }
}
