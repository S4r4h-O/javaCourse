public class SmartKitchen {

  private final CoffeeMaker brewMaster;
  private final DishWasher dishWasher;
  private final Refrigerator iceBox;

  public SmartKitchen() {
    this.brewMaster = new CoffeeMaker();
    this.iceBox = new Refrigerator();
    this.dishWasher = new DishWasher();
  }

  public CoffeeMaker getBrewMaster() {
    return brewMaster;
  }

  public DishWasher getDishWasher() {
    return dishWasher;
  }

  public Refrigerator getIceBox() {
    return iceBox;
  }

  public void setKitchenState(boolean coffeeFlag, boolean fridgeFlag, boolean dishWasherFlag) {
    this.brewMaster.setHasWorkToDo(coffeeFlag);
    this.iceBox.setHasWorkToDo(fridgeFlag);
    this.dishWasher.setHasWorkToDo(dishWasherFlag);
  }

  public void doKitchenWork() {
    this.brewMaster.brewCoffee();
    this.iceBox.orderFood();
    this.dishWasher.doDishes();
  }
}
