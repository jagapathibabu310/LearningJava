//Polymorphism means many + behaviour. depends on situation it behaves differently.
// there are two types of polymorphism. 1. compile time and 2. Runtime.
// Compile time - method over loading
// Runtime - method overriding

package Oops.Polymorphism;

class Calc
{
    public int add(int a, int b)
    {
        return a+b;
    }
    public int add(int a, int b, int c)
    {
        return a+b+c;
    }

}
//method overloading means the same method name but different parameters, and it happens in the same class
public class MethodOverloading
{
    public static void main(String[] args)
    {
        Calc calc = new Calc();
        int result = calc.add(5,6);
        int result1 = calc.add(5,6,7);
        System.out.println(result);
        System.out.println(result1);

    }
}
