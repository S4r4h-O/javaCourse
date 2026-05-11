package com.shefani.solution;

public interface Mappable {

  static double[] stringToLatLon(String location) {
    var splits = location.split(",");
    double lat = Double.parseDouble(splits[0]);
    double lon = Double.parseDouble(splits[1]);
    return new double[] {lat, lon};
  }

  void render();
}
