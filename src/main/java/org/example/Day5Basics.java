package org.example;
/*
New words to remember:
Word	Meaning	In your code
Class	the blank form	Person
Object	a filled form	made by new Person()
Field	a box on the form	String name
Variable	the label for an object	p1, p2
*/

/*
How does Java know which one to use? It looks inside the brackets:
Having two constructors with different inputs is called constructor overloading.

new Person() → nothing passed, so constructor 1
new Person("Amit") → text passed, so constructor 2

If you write no constructor, Java secretly adds an empty one for you. As soon as you write any constructor, Java stops doing that,
 */

/*
extends (inheritance)
Think of a parent and child. A child gets things from the parent without buying them again.
*/

/*
abstract:
Every person works, but each one works differently. A tester finds bugs, and
a developer writes code. So what would you write inside work() in Person? There's no single right answer.
abstract lets the parent say: "Every child must have this, but I won't say how."
*/

/*
interface (the last one)
Some people can drive and some can't. If you put abstract void drive() in Person,
every child would have to drive, which is wrong.
An interface is like a driving licence: only those who have it must be able to drive.
*/
/*
I use an abstract class when related classes share data and code,
but each child must do some things its own way. I use an interface for an ability that only some classes need.
In my example, Person is abstract because every person has a name and works differently.
CanDrive is an interface because not everyone can drive.*/
// This class only holds main, where the program starts
public class Day5Basics {

    public static void main(String[] args) {

        // Create the first object (a new blank form), labelled p1
//        Person p1 = new Person();
        // Write "Ravi" in p1's name box
//        p1.name = "Ravi";

        // Create a second, separate object, labelled p2
//        Person p2 = new Person();
//        p2.name = "Amit";

        // Replace "Ravi" with "Sara" in p1 only. p2 does not change
//        p1.name = "Sara";

        // New way: create and fill in one-step
//        Person p3 = new Person("Sachin");

//        System.out.println(p1.name);  // Sara
//        System.out.println(p2.name);  // Amit

//        System.out.println(p3.name);  // Sachin

        Tester t1 = new Tester();
        t1.name = "Vinayak";
        t1.sayHello();   // Hello, I am Vinayak
        t1.findBug();    // Vinayak found a bug
        t1.drive();

        Tester t2 = new Tester("Sachin");   // passes the name to the parent's constructor
        System.out.println(t2.name);  // Sachin
        t2.sayHello();
        t2.work();  // Sachin is testing using abstract

        Developer d1 = new Developer("Amit");
        d1.work();
//        d1.drive(); // Cannot resolve method 'drive' in 'Developer'

        Person p = new Developer("Amit");
        p.work();        // Amit is Developing

        CanDrive c = new Tester("Sachin");
        c.drive();       // Sachin is driving
    }
}

// The class (blank form): every Person has a name
abstract class Person {
    String name;   // a field: the box where the name is stored

    // Constructor 1: takes nothing, for the old way
    Person() {
    }

    // Constructor 2: takes a name, for the new way
    Person(String name) {
        this.name = name;
    }

    void sayHello() {
        System.out.println("Hello, I am " + name);
    }

    abstract void work();   // no { }, just a rule

}

/*
Word	    Meaning	        Example
extends	    what I am	    a Tester is a Person
implements	what I can do	a Tester can drive

You can have only one parent, but many licences: implements CanDrive, CanSwim.
*/

class Tester extends Person implements CanDrive{
    // Constructor 1: takes nothing, for the old way
    Tester() {
    }

    Tester(String name) {
        super(name);        // give the name to the parent's constructor
    }

    void findBug() {
        System.out.println(name + " found a bug");
    }

    @Override
    void work() {
        System.out.println(name + " is testing");
    }

    /*
    drive() must be public, because interface methods are public by default.
    */
    @Override
    public void drive(){
        System.out.println(name + " is driving");
    }
}

class Developer extends Person{

    //Constructor 2
    Developer(String name){
        super(name);
    }

    @Override
    void work(){
        System.out.println(name + " is Developing");
    }
}

interface CanDrive {
    void drive();      // no { }, just a promise
}

