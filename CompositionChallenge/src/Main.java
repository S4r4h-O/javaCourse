public class Main {

  static void main(String[] args) {
    SmartKitchen kitchen = new SmartKitchen();
    kitchen.setKitchenState(true, false, true);
    kitchen.doKitchenWork();
  }
}
