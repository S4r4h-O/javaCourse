public class Main {

  static void main(String[] args) {

    int nums = 0;
    int count = 0;
    for (int i = 1; count <= 4 && i <= 1000; i++) {
      if ((i % 3 == 0) && (i % 5 == 0)) {
        nums += i;
        count++;
        System.out.printf("Found a match = %d%n", i);
      }
    }
    System.out.println(nums);
  }
}
