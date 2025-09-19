package Oops;

import java.util.Scanner;

class Calculator
{
    public int add(int num1, int num2)
    {
        return num1+num2;
    }

    public String getMeAPen(int cost)
    {
        if(cost>=10)
            return "PEN";
        else
            return "NOTHING";
    }
}

public class ObjectAndClassExample
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter the first number");
        int num1 = scanner.nextInt();
        System.out.println("enter the second number");
        int num2 =scanner.nextInt();

        Calculator calculator = new Calculator();
        int result  = calculator.add(num1,num2);
        System.out.println(result);

        String string = calculator.getMeAPen(5);
        System.out.println(string);

    }
}
