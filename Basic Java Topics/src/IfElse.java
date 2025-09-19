public class IfElse
{
    public static void main(String[] args)
    {
        int age =20;
        if(age >= 18 && age>18)
        {
            System.out.println("ready for vote...");
        }
        else
            System.out.println("not ready for vote...");


        int n = 5;
        int result = 0;
        result = n%2 == 0 ? 10 : 20;
        System.out.println(result);
    }
}
