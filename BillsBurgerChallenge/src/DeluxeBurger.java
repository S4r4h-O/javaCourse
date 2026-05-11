public class DeluxeBurger extends Burger {

  Food deluxe1;
  Food deluxe2;

  public DeluxeBurger(String name, double price) {
    super(name, price);
  }

  public void addToppings(
      String extra1, String extra2, String extra3, String extra4, String extra5) {
    super.addToppings(extra1, extra2, extra3);
    this.deluxe1 = new Food(extra4, "REGULAR", "TOPPING", 0);
    this.deluxe1 = new Food(extra5, "REGULAR", "TOPPING", 0);
  }

  @Override
  protected void printItemizedList() {
    super.printItemizedList();
    if (deluxe1 != null) deluxe1.printItem();
    if (deluxe2 != null) deluxe2.printItem();
  }

  @Override
  public double getExtraPrice(String toppingName) {
    return 0;
  }
}
