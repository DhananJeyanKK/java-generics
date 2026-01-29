package com.learn.generics;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class GenericInheritance_6 {
    static void main() {
        List<String> names = new ArrayList<>();
        names.add("Name 1");
        names.add("Name 1");
       // printList(names);

        List<Integer> numbers = List.of(1,3,4);
       // printList(numbers);
    }

    // It is suppose to allow - but no - The concept of Polymorphism Child class to Parent class type is not
    // allowed
    private static void printList(List<Objects> names) {
     //   names.forEach(System.out::println); - Just reading is fine with Objects.
      //  names.add("Hello"); // Modifying state. Breaking type safety.
    }

    /*
    If you accept super class then you are allowing any extended type so it can create problem.
     */


}
