package com.shefani.ex4;

import java.util.Objects;

public class OrderProcessor {

  private SQLQuery repo;

  public OrderProcessor(SQLQuery sqlQuery) {
    this.repo = Objects.requireNonNull(sqlQuery, "SQLQuery must not be null");
  }

  public void setSqlQuery(SQLQuery sqlQuery) {
    this.repo = sqlQuery;
  }

  public void process(String order) {
    repo.save(order);
  }

  public void show(String id) {
    repo.search(id);
  }
}
