public class Main {

  static void main(String[] args) {
    boolean isValidCpf = CPFValidator.compute("529.982.247-25");
    //    boolean nullCPF = CPFValidator.compute(null);
    System.out.println(isValidCpf);
  }
}
