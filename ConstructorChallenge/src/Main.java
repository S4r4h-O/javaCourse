public class Main {

  static void main(String[] args) {

    Customer customer = new Customer("Tim", 1000, "tim@email.com");
    System.out.println(customer.name());
    System.out.println(customer.creditLimit());
    System.out.println(customer.emailAddress());

    Customer secondCustomer = new Customer();
    System.out.println(secondCustomer.name());
    System.out.println(secondCustomer.creditLimit());
    System.out.println(secondCustomer.emailAddress());

    Customer thirdCustomer = new Customer("Joe", "joe@email.com");
    System.out.println(thirdCustomer.name());
    System.out.println(thirdCustomer.creditLimit());
    System.out.println(thirdCustomer.emailAddress());
  }
}
