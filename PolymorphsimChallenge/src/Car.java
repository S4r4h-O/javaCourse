public class Car {

  private final String description;
  private final int topSpeed;

  public Car(String description) {
    this(description, 0);
  }

  public Car(String description, int topSpeed) {
    this.description = description;
    this.topSpeed = topSpeed;
  }

  public void startEngine() {
    System.out.println("Car -> startEngine");
  }

  public void drive() {
    System.out.println("Car -> driving, type is " + getClass().getSimpleName());
    runEngine();
  }

  protected void runEngine() {
    System.out.println("Car -> runEngine");
  }

  public String getDescription() {
    return description;
  }

  public int getTopSpeed() {
    return topSpeed;
  }
}
