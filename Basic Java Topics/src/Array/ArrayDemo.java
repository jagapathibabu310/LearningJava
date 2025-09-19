package Array;

public class ArrayDemo
{
    public static void main(String[] args)
    {
        int num[] = new int[4];
        num[0] = 5;
        num[1] = 6;
        num[2] = 7;
        num[3] = 8;

        for (int i : num)
        {
            System.out.println(i);
        }

    }
}
