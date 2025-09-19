package Oops.encapsulation;

class Human
{
    private String name ="Jaan";
    private int age = 25;
    public String getName()
    {
        return name;
    }
    public void setName(String name)
    {
//        this keyword refers to the current object
        this.name = name;
    }
    public int getAge()
    {
        return age;
    }
    public void setAge(int age)
    {
        this.age = age;
    }
}

//Encapsulation means closing tight that no one can use outsiders
// eg: if they want information first, they need to ask then only we can provide the information.
//Here binding the data with methods and getting through the methods
public class EncapsulationDemo
{
    public static void main(String[] args)
    {
        Human human = new Human();
        System.out.println(human.getName() + " : "+ human.getAge());
    }
}
