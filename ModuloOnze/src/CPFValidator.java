import java.util.Objects;

public class CPFValidator {

  public static boolean compute(String cpf) throws InvalidCPFException, CPFLengthException {
    Objects.requireNonNull(cpf, "CPF can not be null");

    String removedChars = cpf.replaceAll("[/\\-.]", "");
    if (removedChars.length() != 11) {
      throw new CPFLengthException("Invalid CPF length: " + removedChars.length());
    }

    if (removedChars.chars().distinct().count() == 1) {
      throw new InvalidCPFException("All the numbers are the same");
    }

    // First verification code
    int sumFirstDigit = 0;
    for (int i = 10; i >= 2; i--) {
      sumFirstDigit += i * (removedChars.charAt(10 - i) - '0');
    }

    int moduloFirstDigit = sumFirstDigit % 11;
    if (moduloFirstDigit < 2) {
      moduloFirstDigit = 0;
    } else {
      moduloFirstDigit = 11 - moduloFirstDigit;
    }

    // Second verification code
    int sumSecondDigit = 0;
    for (int i = 11; i >= 3; i--) {
      sumSecondDigit += i * (removedChars.charAt(11 - i) - '0');
    }
    sumSecondDigit += moduloFirstDigit * 2;

    int moduloSecondDigit = sumSecondDigit % 11;
    if (moduloSecondDigit < 2) {
      moduloSecondDigit = 0;
    } else {
      moduloSecondDigit = 11 - moduloSecondDigit;
    }

    return moduloFirstDigit == removedChars.charAt(9) - '0'
        && moduloSecondDigit == removedChars.charAt(10) - '0';
  }
}
