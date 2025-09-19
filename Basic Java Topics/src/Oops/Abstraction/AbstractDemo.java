package Oops.Abstraction;

abstract class  Car
{
    public abstract void drive();
    public abstract void fly();
    public void playMusic()
    {
        System.out.println("Music is playing...");
    }
}

abstract class Skoda extends Car
{
    @Override
    public void drive() {
        System.out.println("driving...");
    }
}
class Thar extends Skoda{

    @Override
    public void fly() {
        System.out.println("Thar is flying...");
    }
}

//Abstract class contains normal and abstract methods. We can create multiple abstract methods in
//Abstract class. We can't create the object of abstract class.
public class AbstractDemo
{
    public static void main(String[] args)
    {
        Thar thar = new Thar();
        thar.drive();
        thar.playMusic();
        thar.fly();

    }
}
