package com.learn.generics.zoo;

/*
Class first, Interface next in Extends.
You can't give , Seperated Animal, Eats it will assume as another element.
 */
public class Cage<T extends Animal & Eats & Runs> {
    //The behavior of Cage is applied to all the animals. Any animals are allowed in Cage.

    // private Object animal1
    // private Object animal2 .. You can add multiple Animals but it keeps changing.
    // Now, We have Generics to accept.

    public Cage(T  animal, T animal1){
        this.animal = animal;
        this.animal1 = animal1;
    }

    public T getAnimal() {
        return animal;
    }

    public void setAnimal(T animal) {
        this.animal = animal;
    }

    private T animal;

    public T getAnimal1() {
        return animal1;
    }

    public void setAnimal1(T animal1) {
        this.animal1 = animal1;
    }

    public static <E extends Animal & Eats & Runs> boolean isCompatible(E animal, E animal1){
        return animal.getType().equals(animal1.getType());
    }

    public void feedAnimal(){
      //  animal.eat() - but it doesn't know.
        animal.eat();
        animal1.eat();
        animal.run();
        animal1.run();
    }

    private T animal1;



}
