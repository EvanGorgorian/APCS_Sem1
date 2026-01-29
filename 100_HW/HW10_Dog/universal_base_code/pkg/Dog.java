/*
 *  Author: [Your Name]
 *  Date: [Today's Date]
 */

package pkg;
import java.util.Scanner;
import java.util.Random;

public class Dog {
    // -------GLOBAL VARIABLES-------
    private String name;
    private int age;
    private String breed;

    // -------CONSTRUCTORS-------

    // Empty Constructor
    public Dog() {
        this.name = "Clifford";
        this.age = 3;
        this.breed = "big red dog";
    }

    // Name Constructor
    public Dog(String name) {
        this.name = name;
        this.age = 1;
        this.breed = "dog dog";
    }

    // Name Breed Constructor
    public Dog(String name, String breed) {
        this.name = name;
        this.breed = breed;
        this.age = 1;
    }

    // Name Age Constructor
    public Dog(String name, int age) {
        this.name = name;
        this.age = age;
        this.breed = "dog dog";
    }

    // -------MUTATOR METHODS-------
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    // -------ACCESSOR METHODS-------
    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }

    public String getBreed() {
        return this.breed;
    }

    // -------OTHER METHODS-------

    // 50/50 chance if the dog is sleeping
    public boolean isSleeping() {
        Random rand = new Random();
        return rand.nextBoolean(); // randomly returns true or false
    }

    // Dog barks
    public void bark() {
        System.out.println(this.name + " barks!");
    }
}
