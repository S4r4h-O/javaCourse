public class BankAccount {

  private int accountNumber;
  private double balance;
  private String customerName;
  private String email;
  private String phoneNumber;

  public BankAccount() {
    this(2356, "Default name", "Default email", "Default phone", 2.5);
    System.out.println("Empty constructor called");
  }

  public BankAccount(
      int accountNumber, String customerName, String email, String phoneNumber, double balance) {
    System.out.println("Account constructor with parameters called");
    this.phoneNumber = phoneNumber;
    this.balance = balance;
    this.customerName = customerName;
    this.email = email;
    this.accountNumber = accountNumber;
  }

  public BankAccount(String customerName, String email, String phoneNumber) {
    this(99999, customerName, email, phoneNumber, 100.55);
    //    this.customerName = customerName;
    //    this.email = email;
    //    this.phoneNumber = phoneNumber;
  }

  public int getAccountNumber() {
    return accountNumber;
  }

  public void setAccountNumber(int accountNumber) {
    this.accountNumber = accountNumber;
  }

  public double getBalance() {
    return balance;
  }

  public void setBalance(double balance) {

    this.balance = balance;
  }

  public String getCustomerName() {
    return customerName;
  }

  public void setCustomerName(String customerName) {
    this.customerName = customerName;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
  }

  public void withdraw(double amount) {
    try {
      withdrawFunds(amount);
      System.out.printf(
          "Withdrawal of %.2f processed, Remaining balance = %.2f%n", amount, balance);
    } catch (IllegalArgumentException e) {
      System.out.printf("Insufficient funds! You have only $%.2f in your account", balance);
    }
  }

  private void withdrawFunds(double amount) throws IllegalArgumentException {
    if (this.balance - amount < 0) {
      throw new IllegalArgumentException();
    }
    this.balance -= amount;
  }

  public void deposit(double amount) {
    this.balance += amount;
    System.out.printf("Deposit of %.2f processed, New balance = %.2f%n", amount, balance);
  }
}
