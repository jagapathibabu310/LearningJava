class Car
{
    int wheels = 4;
    public void playMusic()
    {
        System.out.println("Music is playing...");
    }
    class SportsCar
    {
        public void design()
        {
            System.out.println("sportive look design...");
        }
    }
}

public class InnerClassesDemo
{
    public static void main(String[] args)
    {
        Car car = new Car();
        car.playMusic();
        Car.SportsCar sportsCar = car.new SportsCar();
        sportsCar.design();

    }
}
