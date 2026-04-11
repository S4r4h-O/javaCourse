public class Main {

  static void main(String[] args) {

    BankAccount bankAccount = new BankAccount();
    bankAccount.setAccountNumber(102);
    bankAccount.setBalance(1000);
    bankAccount.setCustomerName("Sarah O.");
    bankAccount.setEmail("email@email.com");
    bankAccount.setPhoneNumber("+1 23456789");

    bankAccount.deposit(10);
    System.out.println(bankAccount.getBalance());
    bankAccount.withdraw(1010);
    System.out.println(bankAccount.getBalance());
    bankAccount.withdraw(90);

    BankAccount bobsAccount = new BankAccount(123, "Bob B", "bob@bobemail.com", "+1 23456", 500);
    System.out.println(bobsAccount.getAccountNumber());
    System.out.println(bobsAccount.getBalance());

    BankAccount timsAccount = new BankAccount("Tim", "tim@email.com", "12345");
    System.out.printf(
        "AccountNo: %s; name %s%n", timsAccount.getAccountNumber(), timsAccount.getCustomerName());
  }
}
