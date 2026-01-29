package com.learn.generics.zoo;

public class Zoo {
    static void main() {
        /*
        Created own type of Generic Cage.
         */
        //Cage<Lion> cage = new Cage(new Lion());
     //   cage.setAnimal(new Lion());
      //  cage.setAnimal(new Monkey()); - Not allowed.
        //Cage<Monkey> cage1 = new Cage(new Monkey(), new Lion());  // Compiler doesn't complain. It takes Lion
       // Cage<Monkey> cage2 = new Cage<Monkey>(new Monkey(), new Monkey());
        // Expression allow only Monkey on the right side.
        //Arguments of type specified.

        Monkey monkey1 = new Monkey();
        monkey1.setType("OK");
        Monkey monkey = new Monkey();
        monkey.setType("OK");
        Cage.isCompatible(monkey, monkey1);


    }
}
