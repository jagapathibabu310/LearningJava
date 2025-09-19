package Oops.Inheritance;

// A child class is extending from parent class is called inheritance
public class SimpleInheritanceDemo
{
    public static void main(String[] args)
    {
        ScientificCalc scientificCalc = new ScientificCalc();
        int n1 = scientificCalc.add(5,4);
        int n2 = scientificCalc.sub(9,5);
        int n3 =scientificCalc.multi(9,5);
        int n4 =scientificCalc.div(9,5);
        double n5 = scientificCalc.power(2,3);
        System.out.print(" Add : "+ n1 + " Sub : "+n2 + " Multi : "+ n3 + " Div : "+ n4 + " Power is :" + n5);


    }
}
