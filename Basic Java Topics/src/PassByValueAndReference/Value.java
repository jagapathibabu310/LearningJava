package PassByValueAndReference;

public class Value
{
//    Pass-by-Value (Primitive Type)
    static void changeValue(int n)
    {
        n =10;
    }

    public static void main(String[] args)
    {
        int n = 20;
        changeValue(n);
        System.out.println(n);    //  n value is not changed it will print 20, do not affect the original value

    }
}
