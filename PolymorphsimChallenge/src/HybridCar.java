public class HybridCar extends Car {
  private final double avgKmPerLiter;
  private final int batterySize;
  private final int cylinders;

  public HybridCar(String description, double avgKmPerLiter, int batterySize, int cylinders) {
    this(description, 0, avgKmPerLiter, batterySize, cylinders);
  }

  public HybridCar(
      String description, int topSpeed, double avgKmPerLiter, int batterySize, int cylinders) {
    super(description, topSpeed);
    this.avgKmPerLiter = avgKmPerLiter;
    this.batterySize = batterySize;
    this.cylinders = cylinders;
  }

  public double getAvgKmPerLiter() {
    return avgKmPerLiter;
  }

  @Override
  protected void runEngine() {
    System.out.printf("Hybrid -> switch %d kWh battery on, ready!%n", batterySize);
  }

  @Override
  public void startEngine() {
    System.out.printf("Hybrid -> %d cylinders are fired up.%n", cylinders);
    System.out.printf("Gas -> usage exceeds the average: %.2f %n", avgKmPerLiter);
  }

  public int getBatterySize() {
    return batterySize;
  }

  public int getCylinders() {
    return cylinders;
  }
}
