package com.shefani;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public enum DayOfTheWeek {
  SUN("Sunday"),
  MON("Monday"),
  TUES("Tuesday"),
  WED("Wednesday"),
  THURS("Thursday"),
  FRI("Friday"),
  SAT("Saturday");

  private static final Map<String, DayOfTheWeek> BY_FULL_NAME =
      Arrays.stream(values())
          .collect(Collectors.toUnmodifiableMap(d -> d.fullName, Function.identity()));
  public final String fullName;

  DayOfTheWeek(String fullName) {
    this.fullName = fullName;
  }

  public Optional<DayOfTheWeek> getByFullName(String fullName) {
    Objects.requireNonNull(fullName, "Full name must not be null");
    return Optional.ofNullable(BY_FULL_NAME.get(fullName));
  }
}
