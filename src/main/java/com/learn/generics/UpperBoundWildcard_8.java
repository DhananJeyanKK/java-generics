package com.learn.generics;

import java.util.List;

public class UpperBoundWildcard_8 {
    static void main() {
        List<Integer> numbers = List.of(1,2,3);
        printNumbers(numbers);

        List<Double> doubles = List.of(1.4, 3.6);
        printNumbers(numbers);

       // List<String> strings = List.of("Dhanan", "Jeyan");
      //  printNumbers(strings);
    }

    static void printNumbers(List<? extends Number> numbers){
        numbers.forEach(System.out::println);
    }

    /*

    We saw two extremes
        List<String> - Strictly allowing only one type.
        List<?> - Allows any type.

    What if we want with some restrictions.

        Integer, Double - Those are extends Number class.

        I can't do - static void printNumbers(List<Number> numbers){ - because Inheritance not allowed.

        List<? extends Number> - We tell compiler that whatever we pass should be extending Number.

        This is called Upper bound wildcard - Whatever is subclass of Number type.

        We can't put numbers.add(double) - Same as Object type.



     */
}
