public class loops
{
    public static void main(String[] args)
    {
//      while loop
//        int i = 1;
//        while(i<=3)
//        {
//            System.out.println("hi " + i);
//            int j = 1;
//            while (j<=3)
//            {
//                System.out.println("hello " +i);
//                j++;
//            }
//            i++;
//        }
//        System.out.println("bye " + i);

//       Do-While loop

//        int k = 1;
//        do
//        {
//            System.out.println("hi " + k);
//            k++;
//        }while (k<=3);

//        for loop
        for(int i =1; i<=5; i++)
        {
            System.out.println("DAY  "+ i);
            for(int j =1; j<=9; j++)
            {
                System.out.println("   " + (j+8)+ " - " +(j+9));
            }
        }
    }
}
