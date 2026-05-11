public class ElectricCar extends Car {

  private final double avgKmPerCharge;
  private final int batterySize;

  public ElectricCar(String description, double avgKmPerCharge, int batterySize) {
    this(description, 0, avgKmPerCharge, batterySize);
  }

  public ElectricCar(String description, int topSpeed, double avgKmPerCharge, int batterySize) {
    super(description, topSpeed);
    this.avgKmPerCharge = avgKmPerCharge;
    this.batterySize = batterySize;
  }

  public double getAvgKmPerCharge() {
    return avgKmPerCharge;
  }

  public int getBatterySize() {
    return batterySize;
  }
}
