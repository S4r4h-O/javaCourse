public class Main {

  static void main(String[] args) {
    System.out.println(getQuarter("January"));
    System.out.println(getQuarter("February"));

    Month august = Month.AUGUST;
    System.out.println(Month.getQuarter(august.name()));
    System.out.println(Month.getQuarter("January"));
  }

  public static String getQuarter(String month) {

    return switch (month.toUpperCase()) {
      case "JANUARY", "FEBRUARY", "MARCH" -> "1st";
      case "APRIL", "MAY", "JUNE" -> "2nd";
      case "JULY", "AUGUST", "SEPTEMBER" -> "3rd";
      case "OCTOBER", "NOVEMBER", "DECEMBER" -> "4th";
      default -> String.format("%s is bad", month);
    };
  }

  // Old:
  //  public static String getQuarter(String month) {
  //
  //    switch (month.toUpperCase()) {
  //      case "JANUARY":
  //      case "FEBRUARY":
  //      case "MARCH":
  //        return "1st";
  //      case "APRIL":
  //      case "MAY":
  //      case "JUNE":
  //        return "2nd";
  //      case "JULY":
  //      case "AUGUST":
  //      case "SEPTEMBER":
  //        return "3rd";
  //      case "OCTOBER":
  //      case "NOVEMBER":
  //      case "DECEMBER":
  //        return "4th";
  //    }
  //
  //    return "bad";
  //  }
}
