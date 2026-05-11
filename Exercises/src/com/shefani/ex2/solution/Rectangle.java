package com.shefani.ex2.solution;

public class Rectangle extends GeometricShape {

  private double height;
  private double width;

  public Rectangle(double height, double width) {
    this.height = requireValidDimension(height);
    this.width = requireValidDimension(width);
  }

  public double getWidth() {
    return width;
  }

  public void setWidth(double width) {
    this.width = requireValidDimension(width);
  }

  public double getHeight() {
    return height;
  }

  public void setHeight(double height) {
    this.height = requireValidDimension(height);
  }

  @Override
  public double getArea() {
    return height * width;
  }

  @Override
  public double getPerimeter() {
    return 2 * (width + height);
  }
}
