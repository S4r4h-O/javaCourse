package com.shefani;

public interface Mappable {

  String JSON_PROPERTY =
      """
      "properties": {%s}
      """;

  static void mapIt(Mappable mappable) {
    System.out.printf(JSON_PROPERTY, mappable.toJson());
  }

  String getLabel();

  Geometry getShape();

  String getMarker();

  default String toJson() {
    return """
        "type": "%s", "label": "%s", "marker": "%s"
        """
        .formatted(getShape(), getLabel(), getMarker());
  }
}
