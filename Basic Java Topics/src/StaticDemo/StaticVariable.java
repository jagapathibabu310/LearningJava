package StaticDemo;

class Mobile
{
//    local variables
    String brand;
    int price;
//    static variable is making the class member not an object member
    static String name;
    public void show()
    {
        System.out.println(brand +":" + price + ":" + name);
    }

//    static method we can call directly with the help of Class name
    public static void show1(Mobile mobile)
    {
        System.out.println(mobile.brand +":" + mobile.price + ":" + name);
    }
}

public class StaticVariable
{
    public static void main(String[] args)
    {
        Mobile mobile = new Mobile();

        mobile.brand = "Apple";
        mobile.price = 50000;
        mobile.name = "smartphone";

        Mobile mobile1 = new Mobile();

        mobile1.brand = "samsung";
        mobile1.price = 60000;
        mobile1.name = "smartphone";

//        Mobile.name = "phone";

        mobile.show();
        mobile1.show();
        Mobile.show1(mobile);
    }
}
