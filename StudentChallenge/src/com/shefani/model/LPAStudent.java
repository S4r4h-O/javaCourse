package com.shefani.model;

public class LPAStudent extends Student {

  private final double percentComplete;

  public LPAStudent() {
    percentComplete = random.nextDouble(0, 100.001);
  }

  public double getPercentComplete() {
    return percentComplete;
  }

  @Override
  public boolean matchFiledValue(String fieldName, String value) {
    if (fieldName.equalsIgnoreCase("percentComplete")) {
      return percentComplete <= Integer.parseInt(value);
    }
    return super.matchFiledValue(fieldName, value);
  }

  @Override
  public String toString() {
    return "%s %8.1f%%".formatted(super.toString(), percentComplete);
  }
}
