package com.learn.generics;

import java.util.ArrayList;
import java.util.List;

public class TypedArrays_4 {
    static void main() {

        List<String> namesList = new ArrayList<>();

        addToNames(namesList, "Dhanan");
        addToNames(namesList, "Jeyan");
       // incorrectAddToNames(namesList, 10);
       // System.out.println(namesList);
        //String name2 = namesList.get(2); // This is going to throw exception.


        String[] namesArray = new String[5];
        addToArray(namesArray, "Name 1");
        inCorrectArray(namesArray, 10);  //Array Store Exception. We can't cheat compiler as It is String.
        String anotherName = namesArray[0];

        /*

        Generic type is associated with Expression - Meaning it is assocaited with the variable of
        that particular type.

        In above case, names is a expression - List<String> is associated with names only.

        When you pass this list to a method, It can be with different name so it is no more associated.

        Comparing Generics with another which is run time construct Arrays.

        ARRAYS are RUN TIME CONSTRUCT.

        StringArray is associated with namesArray - It doesn't erase it's type.



         */
    }

    private static void addToArray(String[] namesArray, String s) {
        namesArray[0] = s;
    }

    //Cheat the compiler.
    private static void inCorrectArray(Object[] namesArray, Integer s) {
        namesArray[0] = s;
    }

    private static void addToNames(List<String> names, String dhanan) {
        names.add(dhanan);
    }

    private static void incorrectAddToNames(List names, Integer i) {
        names.add(i);
    }
}
