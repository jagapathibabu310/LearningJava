package Java8Features;

//Functional interface has only one abstract method and may or may not be contained
// one or more default or static methods

//     Can functional interface extend another interface yes or no?

//          Yes, a functional interface can extend another interface,
//          but only if it does not introduce additional abstract methods.

//      🔹 Conclusion
//          ✔ Adding default or static methods → Allowed ✅
//          ❌ Adding another abstract method → Not Allowed (Compilation Error) ❌
@FunctionalInterface
interface A
{
    void show(int i);
}

public class FunctionalInterfaceDemo
{
    public static void main(String[] args)
    {
        A obj = (i) -> System.out.println(" in show " + i );
        obj.show(5);

    }
}
