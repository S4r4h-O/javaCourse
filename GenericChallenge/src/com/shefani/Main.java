package com.shefani;

public class Main {

  static void main(String[] args) {

    Point grandCanyon = new Point("Grand Canyon National Park", new double[] {40.1021, -75.4231});
    Line mississippiRiver =
        new Line(
            "Mississippi River",
            new double[][] {{47.216, -95.2348}, {29.1566, -89.2495}, {35.1556, -90.0659}});

    Layer<Point> points = new Layer<>();
    points.addElement(grandCanyon);
    points.renderLayer();

    Layer<Line> lines = new Layer<>();
    lines.addElement(mississippiRiver);
    lines.renderLayer();
  }
}
