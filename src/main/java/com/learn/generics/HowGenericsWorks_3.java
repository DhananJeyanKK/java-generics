package com.learn.generics;

import java.util.ArrayList;
import java.util.List;

public class HowGenericsWorks_3 {
    static void main() {

        List<String> names = new ArrayList<>();
        addToNames(names, "Dhanan");
        addToNames(names, "Jeyan");
        incorrectAddToNames(names, 10);
        System.out.println(names);
        String name2 = names.get(2); // This is going to throw exception.

        /*

          It's not property of Run time. It's feature of Compile time. This is called Type Erasure.

          Once it compiles - It doesn't contain any information about Generics.

          It's backward compaitable - Generic type of List can be assigned to Non-Generic type.

              List names2 = names;

          List<String> is associated with variable - It is not associated with Object in itself.
          When you take out of the context assign to List then compiler doesn't check.

          ITS COMPILE TIME CONSTRUCT. It is just instructions for compiler.
          When all checked, then it erases the type.

          It's erasing the generic type.


         */
    }

    private static void addToNames(List<String> names, String dhanan) {
        names.add(dhanan);
    }

    //We are not saying the type so it allows to add anything.
    // Instance of list doesn't have property of String type.
    private static void incorrectAddToNames(List names, Integer i) {
        names.add(i);
    }
}
