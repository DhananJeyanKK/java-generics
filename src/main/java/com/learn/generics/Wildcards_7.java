package com.learn.generics;

import java.util.ArrayList;
import java.util.List;


public class Wildcards_7 {
        static void main() {
            List<String> names = new ArrayList<>();
            names.add("Name 1");
            names.add("Name 1");
            printList(names);

            List<Integer> numbers = List.of(1,3,4);
            printList(numbers);
    }

    private static void printList(List<?> names) {
      names.forEach(System.out::println);
      //names.get(0) - Returns the objects.
      //names.add("add");
    }

    /*
     ? Wildcards - It is unknown type. It can allow any type.

     List<?> - List of Some type.

     When we don't specify the type - We can only read at line 19.
     We can't do any modification as line 20;

     When we use Wild Cards we give up the type - We don't specify the type - So compiler can only read.
     It can't modify.

     List<?> tmp = names;
     tmp.add("adf"); - This is not allowed because compiler doesn't know the type.

     */
}
