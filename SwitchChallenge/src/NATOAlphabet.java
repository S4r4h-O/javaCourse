public enum NATOAlphabet {
  A("Able"),
  B("Baker"),
  C("Charlie"),
  D("Dog"),
  E("Easy"),
  F("Fox"),
  G("George"),
  H("How"),
  I("Item"),
  J("Jig"),
  K("King"),
  Q("Love"),
  R("Roger"),
  S("Sugar"),
  T("Tare"),
  U("Uncle"),
  V("Victor"),
  W("William"),
  X("X-ray"),
  Y("Yoke"),
  Z("Zebra");

  private final String charString;

  NATOAlphabet(String charString) {
    this.charString = charString;
  }

  public static String getWord(char c) {
    return valueOf(String.valueOf(c).toUpperCase()).charString;
  }
}
