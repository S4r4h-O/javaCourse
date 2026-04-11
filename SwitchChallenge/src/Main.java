public class Main {

  static void main(String[] args) {

    System.out.println(getNATOWord('B'));
    System.out.println(getNATOWord('E'));
    System.out.println(getNATOWord('H'));
    System.out.println(NATOAlphabet.getWord('K'));
    System.out.println(NATOAlphabet.getWord('G'));
    System.out.println(NATOAlphabet.getWord('c'));
  }

  private static String getNATOWord(char c) {

    return switch (c) {
      case 'A' -> "Able";
      case 'B' -> "Baker";
      case 'C' -> "Charlie";
      case 'D' -> "Dog";
      case 'E' -> "Easy";
      default -> "Not found!";
    };
  }

  // Old:
  //  private static String getNatoWord(char c) {
  //
  //    switch (c) {
  //      case 'A':
  //        return "Able";
  //      case 'B':
  //        return "Baker";
  //      case 'C':
  //        return "Charlie";
  //      case 'D':
  //        return "Dog";
  //      case 'E':
  //        return "Easy";
  //    }
  //
  //    return "Not found";
  //  }
}
