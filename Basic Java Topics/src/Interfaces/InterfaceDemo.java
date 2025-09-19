package Interfaces;

// We can create the variables in interfaces, but by default it is final and static
//when we implement we can get only methods not variables.
//In one class, we can implement multiple interfaces. Whereas abstract class we can extend only one class.
interface A
{
    String name = "Jaan";
    int age = 26;

    void show();
    void config();
}
interface X
{
    void run();
}
class B implements A,X
{

    @Override
    public void show() {
        System.out.println("in show...");
    }

    @Override
    public void config() {
        System.out.println("in config....");
    }

    @Override
    public void run() {
        System.out.println("Running.....");
    }
}
public class InterfaceDemo
{
    public static void main(String[] args)
    {
        B obj = new B();
        obj.show();
        obj.config();
        System.out.println(A.name);
        System.out.println(A.age);
        obj.run();
    }

}
