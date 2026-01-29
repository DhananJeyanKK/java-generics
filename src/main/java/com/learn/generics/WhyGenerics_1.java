package com.learn.generics;

import java.util.ArrayList;


public class WhyGenerics_1 {
    static void main() {

        ArrayList names = new ArrayList();
        names.add("Dhanan");
        names.add("Jeyan");

        ArrayList<String> namesString = new ArrayList<String>();
        //namesString.add(new Date()); - Not allowed.

        /*

        Assume a world without Generics.
        String name = names.get(0); - When you do this, It can't work. It accepts only Object.
        You will have to TypeCast to String.

        String firstName = (String) names.get(0); - It's painful to type cast everytime.
        We can also add something else in your names list. When you cast then you get exception.

        This is why Generics Introduced.

        - Let compiler know that I intend to create List<String> which accepts only String.
        - I don't have to Cast.
        - A type can be of anything String, Your Type, Long, Integer..
        - Primitives are not allowed. It has to be a type. This is why Autoboxing was introduced.










         */
    }
}
