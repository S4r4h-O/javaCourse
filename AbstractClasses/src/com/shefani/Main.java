package com.shefani;

import java.util.ArrayList;
import java.util.List;

public class Main {

  static void main(String[] args) {

    //    Animal animal = new Dog("Wolf", "bug", 100);
    //    animal.makeNoise();
    Dog dog = new Dog("Wolf", "bug", 100);
    doAnimalStuff(dog);

    List<Animal> animals = new ArrayList<>();
    animals.add(dog);
    animals.add(new Dog("German Shepard", "big", 150));
    animals.add(new Fish("Goldfish", "small", 1));
    animals.add(new Fish("Barracuda", "big", 75));
    animals.add(new Dog("Pug", "small", 20));
    animals.add(new Horse("Clydesdale", "large", 1000));

    for (Animal animal : animals) {
      doAnimalStuff(animal);
      if (animal instanceof Mammal currentMammal) {
        currentMammal.shedHair();
      }
    }
  }

  private static void doAnimalStuff(Animal animal) {
    animal.makeNoise();
    animal.move("slow");
  }
}
