class Refrigerator {

  private boolean hasWorkToDo;

  public void setHasWorkToDo(boolean hasWorkToDo) {
    this.hasWorkToDo = hasWorkToDo;
  }

  public void orderFood() {
    if (hasWorkToDo) {
      System.out.println("Ordering food");
      hasWorkToDo = false;
    }
  }
}

class DishWasher {

  private boolean hasWorkToDo;

  public void setHasWorkToDo(boolean hasWorkToDo) {
    this.hasWorkToDo = hasWorkToDo;
  }

  public void doDishes() {
    if (hasWorkToDo) {
      System.out.println("Washing dishes");
      hasWorkToDo = false;
    }
  }
}

class CoffeeMaker {

  private boolean hasWorkToDo;

  public void setHasWorkToDo(boolean hasWorkToDo) {
    this.hasWorkToDo = hasWorkToDo;
  }

  public void brewCoffee() {
    if (hasWorkToDo) {
      System.out.println("Brewing coffee");
      hasWorkToDo = false;
    }
  }
}
