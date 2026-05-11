import java.util.Objects;

public class Food {

  private final String name;
  private final String size;
  private final String type;
  private double price;

  public Food(String name, String size, String type, double price) {
    this.price = price;
    this.name = Objects.requireNonNull(name.toUpperCase(), "Name cannot be null");
    this.size = Objects.requireNonNull(size.toUpperCase(), "Size cannot be null");
    this.type = Objects.requireNonNull(type.toUpperCase(), "Type cannot be null");
  }

  public static void printItem(String name, double price) {
    System.out.printf("%20s: %6.2f%n", name, price);
  }

  public double getPrice() {
    return price;
  }

  public void setPrice(double price) {
    this.price = price;
  }

  public double getAdjustedPrice() {
    return switch (size) {
      case "SMALL" -> getPrice() - 0.5;
      case "MEDIUM" -> getPrice() + 1;
      case "LARGE" -> getPrice() + 1.4;
      default -> getPrice();
    };
  }

  public String getName() {
    if (type.equals("SIDE") || type.equals("DRINK")) {
      return "%s %s".formatted(size, name);
    }
    return name;
  }

  public String getSize() {
    return size;
  }

  public String getType() {
    return type;
  }

  public void printItem() {
    printItem(getName(), getAdjustedPrice());
  }
}
