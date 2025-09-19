package ShallowVsDeepCopy;

class ABC
{
    // instance variable of the class ABC
    int x = 30;
}
public class ShallowCopyExample
{
    public static void main(String[] args)
    {
        // creating an object of the class ABC
        ABC obj1 = new ABC();

        // it will copy the reference, not value
        ABC obj2 = obj1;

        // updating the value to 10
        // using the reference variable obj2
        obj2.x = 10;

        // printing the value of x using reference variable obj1
        System.out.println("The value of x is: " + obj1.x);


    }
}
