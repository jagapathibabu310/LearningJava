package Strings;

import java.time.LocalDate;

public class StringDemo
{
    public static void main(String[] args)
    {
//      String is immutable in java
        String name = "Jagapathi";
        name = name + " Babu";
        System.out.println(name);

//     don't create a new object, it will give single object reference for both s1 and s2
        String s1 = "Jaan";
        String s2 = "Jaan";
        System.out.println(s1 == s2);
    }
}
