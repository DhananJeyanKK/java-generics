package com.learn.generics;

import java.util.Iterator;
import java.util.List;

public class ParameterizedTypes_2 {
    static void main() {

        List<Integer> list = List.of(10, 30);
        Iterator<Integer> iterator = list.iterator(); // Another Generics is sent back.
        int first = list.getFirst();


        /*

        List<E> - Parameterized Type is created like this. E can be of anything.

        When you create List<Integer> - All E is replaced with Integer.

        Parameter you pass is associated with expression. list is expression - when you pass then it knows it
        is Integer.







         */
    }
}
