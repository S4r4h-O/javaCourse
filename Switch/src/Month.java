import java.util.Objects;

public enum Month {
  JANUARY(1),
  FEBRUARY(1),
  MARCH(1),
  APRIL(2),
  MAY(2),
  JUNE(2),
  JULY(3),
  AUGUST(3),
  SEPTEMBER(3),
  OCTOBER(4),
  NOVEMBER(4),
  DECEMBER(4);

  private final int quarter;

  Month(int quarter) {
    this.quarter = quarter;
  }

  public static int getQuarter(String month) {
    Objects.requireNonNull(month, "month");
    return valueOf(month.toUpperCase()).quarter;
  }

  public static int getNumber(String m) {
    Objects.requireNonNull(m, "month");
    return valueOf(m.toUpperCase()).ordinal();
  }
}
