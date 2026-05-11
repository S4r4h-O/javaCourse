package com.shefani.ex2;

public class Rectangle {

  private double height;
  private double width;

  public Rectangle(double height, double width) {
    this.height = requireValidDimension(height);
    this.width = requireValidDimension(width);
  }

  public double getHeight() {
    return height;
  }

  public void setHeight(double height) {
    this.height = requireValidDimension(height);
  }

  private double requireValidDimension(double d) {
    if (d <= 0) {
      throw new IllegalArgumentException("Dimensions can not be equal or less than 0");
    }

    return d;
  }

  public double getWidth() {
    return width;
  }

  public void setWidth(double width) {
    this.width = requireValidDimension(width);
  }
}
