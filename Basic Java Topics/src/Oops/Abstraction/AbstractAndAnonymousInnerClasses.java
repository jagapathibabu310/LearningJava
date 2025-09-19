package Oops.Abstraction;

abstract class A
{
    public abstract void show();
    public abstract void config();
}
public class AbstractAndAnonymousInnerClasses
{
    public static void main(String[] args)
    {
        A obj = new A()
//  we cannot directly create the object of abstract class, but we can create the object of
//  abstract class using anonymous inner class.
//  we can create multiple abstract methods and provide implementation below.
        {
            public void show()
            {
                System.out.println(" in new show....");
            }

            public void config()
            {
                System.out.println(" in config....");

            }
        };
        obj.show();
        obj.config();
    }
}
