package com.shofani;

import java.util.HashSet;
import java.util.Set;

public class Contact {

  private final String name;
  private Set<String> emails = new HashSet<>();
  private Set<String> phones = new HashSet<>();

  public Contact(String name) {
    this(name, null);
  }

  public Contact(String name, String email) {
    this(name, email, 0);
  }

  public Contact(String name, long phone) {
    this(name, null, phone);
  }

  public Contact(String name, String email, long phone) {
    this.name = name;
    if (email != null) {
      this.emails.add(email);
    }
    if (phone > 0) {
      this.phones.add(formatPhoneNumber(phone));
    }
  }

  public static String formatPhoneNumber(long number) {
    String inParenthesis = String.valueOf(number).substring(0, 3);
    String preDash = String.valueOf(number).substring(3, 6);
    String postDash = String.valueOf(number).substring(6);
    return "(%s) %s-%s".formatted(inParenthesis, preDash, postDash);
  }

  public String getName() {
    return name;
  }

  @Override
  public String toString() {
    return String.format("%s: %s %s", name, emails, phones);
  }

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;

    Contact contact = (Contact) o;
    return getName().equals(contact.getName());
  }

  @Override
  public int hashCode() {
    return 33 * getName().hashCode();
  }

  public void addEmail(String companyName) {
    String[] names = name.split(" ");
    String email =
        String.format(
            "%c%s%s.com",
            name.charAt(0), names[names.length - 1], companyName.replace(" ", "").toLowerCase());
    if (!emails.add(email)) {
      System.out.printf("%s already has email %s%n", name, email);
    } else {
      System.out.printf("%s now has email %s%n", name, email);
    }
  }

  public void replaceEmailIfExists(String oldEmail, String newEmail) {
    if (emails.contains(oldEmail)) {
      emails.remove(oldEmail);
      emails.add(newEmail);
    }
  }

  public Contact mergeContactData(Contact contact) {
    Contact newContact = new Contact(name);
    newContact.phones = new HashSet<>(this.phones);
    newContact.emails = new HashSet<>(this.emails);
    newContact.phones.addAll(contact.phones);
    newContact.emails.addAll(contact.emails);
    return newContact;
  }
}