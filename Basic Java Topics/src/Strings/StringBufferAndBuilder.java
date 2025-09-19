package Strings;

public class StringBufferAndBuilder
{
    public static void main(String[] args)
    {
//      String buffer and builder both are mutable strings, but the
//      only difference is buffer is Thread safe and builder is not Thread safe.
        StringBuffer sb = new StringBuffer("Jagapathi");
        sb.append(" Babu ");
        sb.insert(15, "P");
        System.out.println(sb);
    }
}
