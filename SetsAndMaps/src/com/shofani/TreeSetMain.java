package com.shofani;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.NavigableSet;
import java.util.TreeSet;

public class TreeSetMain {

  public static void main(String[] args) {
    List<Contact> phones = ContactData.getData("phone");
    List<Contact> emails = ContactData.getData("email");

    //    NavigableSet<Contact> sorted = new TreeSet<>(phones);
    Comparator<Contact> mySort = Comparator.comparing(Contact::getName);
    NavigableSet<Contact> sorted = new TreeSet<>(mySort);
    sorted.addAll(phones);
    sorted.forEach(System.out::println);

    NavigableSet<String> justNames = new TreeSet<>();
    phones.forEach(contact -> justNames.add(contact.getName()));
    System.out.println(justNames);

    NavigableSet<Contact> fullSet = new TreeSet<>(sorted);
    fullSet.addAll(emails);
    fullSet.forEach(System.out::println);

    List<Contact> fullList = new ArrayList<>(phones);
    fullList.addAll(emails);
    fullList.sort(sorted.comparator());
    System.out.println("-".repeat(25));
    fullList.forEach(System.out::println);

    Contact min = Collections.min(fullSet, fullSet.comparator());
    Contact max = Collections.max(fullSet, fullSet.comparator());

    Contact first = fullSet.first();
    Contact last = fullSet.last();

    System.out.println("-".repeat(25));
    System.out.printf("min = %s, first = %s %n", min.getName(), first.getName());
    System.out.printf("max = %s, last = %s %n", max.getName(), last.getName());
    System.out.println("-".repeat(25));

    NavigableSet<Contact> copiedSet = new TreeSet<>(fullSet);
    System.out.printf("first element = %s%n", copiedSet.pollFirst());
    System.out.printf("last element = %s%n", copiedSet.pollLast());
    copiedSet.forEach(System.out::println);
    System.out.println("-".repeat(25));

    Contact daffy = new Contact("Daffy Duck");
    Contact daisy = new Contact("Daisy Duck");
    Contact snoopy = new Contact("Snoopy");
    Contact archie = new Contact("Archie");

    for (Contact c : List.of(daffy, daisy, last, snoopy)) {
      System.out.printf("ceiling(%s)=%s%n", c.getName(), fullSet.ceiling(c));
      System.out.printf("higher(%s)=%s%n", c.getName(), fullSet.higher(c));
    }

    for (Contact c : List.of(daffy, daisy, first, archie)) {
      System.out.printf("floor(%s)=%s%n", c.getName(), fullSet.floor(c));
      System.out.printf("lower(%s)=%s%n", c.getName(), fullSet.lower(c));
    }

    NavigableSet<Contact> descendingSet = fullSet.descendingSet();

    Contact lastContact = descendingSet.pollLast();
    System.out.printf("removed %s%n", lastContact);
    descendingSet.forEach(System.out::println);
    System.out.println("-".repeat(25));
    fullSet.forEach(System.out::println);
    System.out.println("-".repeat(25));

    Contact marion = new Contact("Maid Marion");
    var headSet = fullSet.headSet(marion, true);
    headSet.forEach(System.out::println);
    System.out.println("-".repeat(25));

    var tailSet = fullSet.tailSet(marion, false);
    tailSet.forEach(System.out::println);
    System.out.println("-".repeat(25));

    Contact linus = new Contact("Linus Van Pelt");
    var subset = fullSet.subSet(linus, false, marion, true);
    subset.forEach(System.out::println);
  }
}