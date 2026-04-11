public class Main {

  static void main(String[] args) {

    for (int i = 0; i <= 5; i++) {
      LPAStudent s =
          new LPAStudent(
              "S92300" + i,
              switch (i) {
                case 1 -> "Mary";
                case 2 -> "Carol";
                case 3 -> "Tim";
                case 4 -> "Harry";
                case 5 -> "Lisa";
                default -> "Anonymous";
              },
              "05/11/1985",
              "Java Masterclass");
      System.out.println(s);
    }

    Student pojoStudent = new Student("S923006", "Ann", "05/11/1985", "Java Masterclass");
    LPAStudent recordStudent = new LPAStudent("S923007", "Bill", "05/11/1985", "Java Masterclass");

    System.out.println(pojoStudent);
    System.out.println(recordStudent);

    pojoStudent.setClassList(String.format("%s, Java OCP Exam 829", pojoStudent.getClassList()));
    System.out.printf("%s is taking %s%n", pojoStudent.getName(), pojoStudent.getClassList());
    System.out.printf("%s is taking %s%n", recordStudent.name(), recordStudent.classList());
  }
}
