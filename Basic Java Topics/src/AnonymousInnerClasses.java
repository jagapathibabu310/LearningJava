
class A
{
    public void show()
    {
        System.out.println("in A show....");

    }
}
//class B extends A
//{
//    public void show()
//    {
//        System.out.println("in B show....");
//    }
//}

public class AnonymousInnerClasses
{
    public static void main(String[] args)
    {
//        Below is the e.g., of anonymous inner class, instead of creating new class,
//        we can override the method and change the behavior.
        A obj = new A()
        {
            public void show()
            {
                System.out.println("in new show...");
            }
        };
        obj.show();
    }
}
