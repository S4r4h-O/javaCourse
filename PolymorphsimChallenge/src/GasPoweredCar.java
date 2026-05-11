public class GasPoweredCar extends Car {

  private final double avgKmPerLitre;
  private final int cylinders;

  public GasPoweredCar(String description, double avgKmPerLitre, int cylinders) {
    this(description, 0, avgKmPerLitre, cylinders);
  }

  public GasPoweredCar(String description, int topSpeed, double avgKmPerLitre, int cylinders) {
    super(description, topSpeed);
    this.avgKmPerLitre = avgKmPerLitre;
    this.cylinders = cylinders;
  }

  @Override
  protected void runEngine() {
    System.out.printf("Gas -> All %d cylinders are fired up, Ready!%n", cylinders);
  }

  @Override
  public void startEngine() {
    System.out.printf("Gas -> usage exceeds the average: %.2f%n", avgKmPerLitre);
  }

  public double getAvgKmPerLitre() {
    return avgKmPerLitre;
  }

  public int getCylinders() {
    return cylinders;
  }
}
