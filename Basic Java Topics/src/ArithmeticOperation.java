public class ArithmeticOperation
{
    public static void main(String[] args)
    {
            int a = 11;
            int b = 5;
            int c = a+b;
            int d = a-b;
            int e = a*b;
            int f = a/b;
            int g = a%b;

        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);
        System.out.println(g);

        boolean result = a>b && b>a;
        boolean result1 = a>b || b>a;
        System.out.println(result);
        System.out.println(result1);
        System.out.println(!result1);
    }
}