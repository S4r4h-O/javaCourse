public enum DayOfWeek {
  SUNDAY(0),
  MONDAY(1),
  TUESDAY(2),
  WEDNESDAY(3),
  THURSDAY(4),
  FRIDAY(5),
  SATURDAY(6);

  private final int number;

  DayOfWeek(int number) {
    this.number = number;
  }

  public static DayOfWeek getDayByNumber(int n) {
    if (n < 0 || n > 6) {
      throw new IndexOutOfBoundsException(String.format("Day of index %d is invalid", n));
    }

    return DayOfWeek.values()[n];
  }

  public int getNumber() {
    return number;
  }
}
