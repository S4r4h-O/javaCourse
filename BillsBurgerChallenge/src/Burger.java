import java.util.ArrayList;
import java.util.List;

public class Burger extends Food {
  private List<Food> extras;

  public Burger(String name, double price) {
    super(name, "Medium", "Burger", price);
  }

  public List<Food> getExtras() {
    return extras;
  }

  public void setExtras(List<Food> extras) {
    this.extras = extras;
  }

  @Override
  public String getName() {
    return super.getName() + " BURGER";
  }

  @Override
  public double getAdjustedPrice() {
    Food e1 = extras.get(0);
    Food e2 = extras.get(1);
    Food e3 = extras.get(2);

    return getPrice()
        + ((e1 == null) ? 0 : e1.getAdjustedPrice())
        + ((e2 == null) ? 0 : e2.getAdjustedPrice())
        + ((e3 == null) ? 0 : e3.getAdjustedPrice());
  }

  public double getExtraPrice(String toppingName) {
    return switch (toppingName.toUpperCase()) {
      case "AVOCADO", "CHEESE" -> 1.0;
      case "BACON", "HAM", "SALAMI" -> 1.5;
      default -> 0.0;
    };
  }

  public void addToppings(String extra1, String extra2, String extra3) {
    if (this.extras == null) {
      this.extras = new ArrayList<>();
      this.extras.add(null);
      this.extras.add(null);
      this.extras.add(null);
    }
    this.extras.set(0, new Food(extra1, "REGULAR", "TOPPING", getExtraPrice(extra1)));
    this.extras.set(1, new Food(extra2, "REGULAR", "TOPPING", getExtraPrice(extra2)));
    this.extras.set(2, new Food(extra3, "REGULAR", "TOPPING", getExtraPrice(extra3)));
  }

  protected void printItemizedList() {
    printItem("BASE BURGER", getPrice());
    if (extras != null) {
      Food e1 = this.extras.get(0);
      Food e2 = this.extras.get(1);
      Food e3 = this.extras.get(2);
      if (e1 != null) {
        e1.printItem();
      }
      if (e2 != null) {
        e2.printItem();
      }
      if (e3 != null) {
        e3.printItem();
      }
    }
  }

  @Override
  public void printItem() {
    printItemizedList();
    System.out.println("-".repeat(30));
    super.printItem();
  }
}
