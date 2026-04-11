public record Customer(String name, double creditLimit, String emailAddress) {

  public Customer() {
    this("John Doe", "email@address.com");
  }

  public Customer(String name, String emailAddress) {
    this(name, 10.5, emailAddress);
  }
}
