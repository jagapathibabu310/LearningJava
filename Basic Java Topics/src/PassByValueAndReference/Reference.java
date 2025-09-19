package PassByValueAndReference;

class Person
{
    String name;
}
public class Reference
{
    public static void modify(Person p)
    {
        p.name = "Jaan";
    }

    public static void main(String[] args)
    {
        Person person = new Person();
        person.name = "Jagapathi";
        modify(person);
        System.out.println(person.name);

    }
}
