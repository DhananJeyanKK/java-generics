package com.learn.generics;

import java.util.ArrayList;
import java.util.List;

public class LowerBound_10 {

    /*
    PECS - Producer Extends Consumer Super.
     */


    static void main() {
        List<Integer> numbers = List.of(1,2,3);
       // printNumbers(numbers);

        List<Double> doubles = List.of(1.4, 3.6);
       // printNumbers(numbers);

        List<Number> numberList = new ArrayList<>();
        numberList.add(32);
        numberList.add(23434L);
        addToList(numberList, 23.34);
        addToList(numberList, 9L);
        printNumbers(numberList);

    }

    //It should be Number or object type. It can't be subclass type.
    private static void addToList(List<? super Number> numbers, Number i) {
        numbers.add(i);
    }

    static void printNumbers(List<? extends Number> numbers){
        numbers.forEach(System.out::println);
    }


    /*

    Upper bound - Reading Collection.
    If you want to write - Lower bound Collection.



     */
}
