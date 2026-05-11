public class Main {

  static void main() {
    //    Order regularMeal = new Order();
    //    regularMeal.addBurgerToppings("MAYO", "CHICKEN", "CHEDDAR");
    //    regularMeal.printItemizedList();
    //
    //    Order secondMeal = new Order("Turkey", "7-up", "chili");
    //    secondMeal.addBurgerToppings("LETTUCE", "CHEESE", "MAYO");
    //    secondMeal.printItemizedList();

    Order deluxeMeal = new Order("deluxe", "7-up", "chili");
    deluxeMeal.addBurgerToppings("AVOCADO", "BACON", "LETTUCE", "CHEESE", "MAYO");
    deluxeMeal.printItemizedList();
    System.out.println(deluxeMeal.getFoods());
  }
}
