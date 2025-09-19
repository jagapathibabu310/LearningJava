package StaticDemo;

//      Static methods can be overloaded, but not overridden,
//      because they belong to the class and not the instance. Overriding works only with instance methods.
class Mobile1 {
    String brand;
    int price;
    static String name;

    static
    {
        name = "Phone";
        System.out.println("In static block.....");
    }

    public Mobile1() {
        brand = "";
        price = 200;
        System.out.println("In Constructor......");
    }

    public void show() {
        System.out.println(brand + ":" + price + ":" + name);
    }
}

public class StaticBlock
{
    public static void main(String[] args)
    {
        Mobile1 mobile1 = new Mobile1();

        mobile1.brand = "Apple";
        mobile1.price = 50000;
        mobile1.name = "smartphone";

        Mobile1 mobile2 = new Mobile1();

        mobile1.show();

    }
}
