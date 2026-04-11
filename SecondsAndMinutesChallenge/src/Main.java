public class Main {

  static void main(String[] args) {

    //        System.out.println(getDurationString(-3945));
    System.out.println(getDurationString(3945));
    System.out.println(getDurationString(65, 45));
  }

  public static String getDurationString(int seconds) {
    if (seconds < 0) {
      throw new ArithmeticException("Seconds can't be less than 0");
    }
    int minutes = seconds / 60;
    int remainingSeconds = seconds % 60;

    return getDurationString(minutes, remainingSeconds);
  }

  public static String getDurationString(int minutes, int seconds) {
    if (minutes < 0) {
      throw new ArithmeticException("Minutes can't be less than 0");
    }

    if (seconds < 0 || seconds > 59) {
      throw new ArithmeticException("Seconds can't be less than 0 or greater than 59");
    }

    int hours = minutes / 60;

    int remainingMinutes = minutes % 60;

    return String.format("%dh %dm %ds", hours, remainingMinutes, seconds);
  }
}
