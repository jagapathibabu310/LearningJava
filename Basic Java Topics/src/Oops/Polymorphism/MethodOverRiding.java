package Oops.Polymorphism;


import Oops.Inheritance.AdvanceCalc;

class Calculator
{
    public int add(int n1, int n2)
    {
        return  n1 + n2;
    }
}

class AdvCalc extends Calculator
{
    public int add(int n1, int n2)
    {
        return  n1 + n2 + 1;
    }
}
//Method overriding means same methods and same parameters with different definition in different class.
public class MethodOverRiding
{
    public static void main(String[] args)
    {
        AdvCalc advCalc = new AdvCalc();
        int n = advCalc.add(5,3);
        System.out.println(n);
    }
}
