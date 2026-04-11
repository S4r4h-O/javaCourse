public class Main {

  static void main(String[] args) {

    Car car = new Car();
    //    car.setMake("Porsche");
    car.setMake("Maserati");
    car.setModel("Carrera");
    car.setDoors(2);
    car.setConvertible(true);
    car.setColor("black");
    System.out.printf("make = %s%n", car.getMake());
    System.out.printf("model = %s%n", car.getModel());
    car.describeCar();

    Car targa = new Car();
    car.setMake("Porsche");
    car.setModel("Targa");
    car.setDoors(2);
    car.setConvertible(false);
    car.setColor("red");
    targa.describeCar();
  }
}
