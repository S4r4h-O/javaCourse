import java.util.ArrayList;
import java.util.List;

public class Order {

  private List<Food> foods;

  public Order() {
    this.foods = getDefaultOrder();
  }

  public Order(String burgerType, String drinkType, String sideType) {
    this.foods = new ArrayList<>();
    this.foods.add(
        burgerType.equalsIgnoreCase("deluxe")
            ? new DeluxeBurger(burgerType, 8.5)
            : new Burger(burgerType, 4.0));
    this.foods.add(new Food(drinkType, "SMALL", "DRINK", 1.2));
    this.foods.add(new Food(sideType, "SMALL", "SIDE", 1.5));
  }

  private List<Food> getDefaultOrder() {
    return List.of(
        new Burger("Regular", 4.0),
        new Food("Pepsi", "SMALL", "DRINK", 1.4),
        new Food("Fries", "SMALL", "SIDE", 1.2));
  }

  public List<Food> getFoods() {
    return foods;
  }

  public void setFoods(List<Food> foods) {
    this.foods = foods;
  }

  public double getTotalPrice() {
    Food burger = foods.get(0);
    Food drink = foods.get(1);
    Food side = foods.get(2);
    if (burger instanceof DeluxeBurger) {
      return burger.getAdjustedPrice();
    }
    return burger.getAdjustedPrice() + drink.getAdjustedPrice() + side.getAdjustedPrice();
  }

  public void addBurgerToppings(String extra1, String extra2, String extra3) {
    Burger burger = (Burger) foods.getFirst();
    burger.addToppings(extra1, extra2, extra3);
  }

  public void addBurgerToppings(
      String extra1, String extra2, String extra3, String extra4, String extra5) {
    Burger burger = (Burger) foods.getFirst();
    if (burger instanceof DeluxeBurger deluxeBurger) {
      deluxeBurger.addToppings(extra1, extra2, extra3, extra4, extra5);
    } else burger.addToppings(extra1, extra2, extra3);
  }

  public void printItemizedList() {
    Food burger = foods.get(0);
    Food drink = foods.get(1);
    Food side = foods.get(2);

    burger.printItem();
    if (burger instanceof DeluxeBurger) {
      Food.printItem(drink.getName(), 0);
      Food.printItem(side.getName(), 0);
    } else {
      drink.printItem();
      side.printItem();
    }
    System.out.println("-".repeat(30));
    Food.printItem("TOTAL PRICE", getTotalPrice());
  }
}
