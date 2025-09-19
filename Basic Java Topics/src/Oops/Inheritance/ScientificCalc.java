package Oops.Inheritance;

//It is multilevel inheritance eg: ScientificCalc extends AdvanceCalc and AdvanceCalc extends Calc.
public class ScientificCalc extends AdvanceCalc
{
    public double power(int n1, int n2)
    {
        return Math.pow(n1,n2);
    }
}
