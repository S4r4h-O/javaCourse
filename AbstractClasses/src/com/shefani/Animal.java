package com.shefani;

abstract class Mammal extends Animal {

  public Mammal(String type, String size, double weight) {
    super(type, size, weight);
  }

  @Override
  public void move(String speed) {
    System.out.print(getExplicitType() + " ");
    System.out.println(speed.equals("slow") ? "walks" : "runs");
  }

  public abstract void shedHair();
}

public abstract class Animal {

  private final String size;
  private final double weight;
  protected String type;

  public Animal(String type, String size, double weight) {
    this.type = type;
    this.size = size;
    this.weight = weight;
  }

  public abstract void move(String speed);

  public abstract void makeNoise();

  public final String getExplicitType() {
    return getClass().getSimpleName() + " (" + type + ")";
  }
}
