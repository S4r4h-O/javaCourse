public class Main {

  static void main(String[] args) {

    Student max = new Student("Max", 21);
    System.out.println(max);

    PrimarySchoolStudent jimmy = new PrimarySchoolStudent("Jimmy", 8, "Carole");
    System.out.println(jimmy);
  }
}

class Student {

  private final String name;
  private final int age;
  protected Integer a;

  Student(String name, int age) {
    this.name = name;
    this.age = age;
  }

  //  @Override
  //  public String toString() {
  //    return super.toString();
  //  }

  @Override
  public String toString() {
    return name + " is " + age;
    //    return "Student{" + "name='" + name + '\'' + ", age=" + age + '}';
  }
}

class PrimarySchoolStudent extends Student {

  private final String parentName;

  public PrimarySchoolStudent(String name, int age, String parentName) {
    super(name, age);
    this.parentName = parentName;
  }

  @Override
  public String toString() {
    return String.format("%s's kid, %s%n", parentName, super.toString());
  }
}
