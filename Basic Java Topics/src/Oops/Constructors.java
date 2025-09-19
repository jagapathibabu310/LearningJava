package Oops;

// A constructor is look like a method. Your constructor name should be the same as
// class name compulsory, and it doesn't have any return type.
// Every time we call the class object, it will also call the constructor
// A constructor having a parameters it is called parameterized constructor.
public class Constructors
{
    int age;
    String name;

    public Constructors()
    {
//        Default constructor
    }
    public Constructors(int age, String name)
    {
//        Parameterised constructor
        this.age = age;
        this.name = name;
    }

}
