package com.shefani;

import java.util.ArrayList;
import java.util.List;

public class Layer<T extends Mappable> {

  private List<T> elements = new ArrayList<>();

  public Layer() {}

  public Layer(List<T> elements) {
    this.elements = elements;
  }

  public void addElement(T element) {
    this.elements.add(element);
  }

  public void renderLayer() {

    for (T t : elements) {
      t.render();
    }
  }
}
