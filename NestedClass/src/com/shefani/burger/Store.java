package com.shefani.burger;

public class Store {

  static void main(String[] args) {

    Meal regularMeal = new Meal();
    regularMeal.addTopping("Ketchup", "Mayo", "Bacon", "Cheddar");
    System.out.println(regularMeal);

    Meal USRegularMeal = new Meal(0.68);
    System.out.println(USRegularMeal);
  }
}
