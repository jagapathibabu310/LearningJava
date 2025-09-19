package DesignPatternInJava;

public class Singleton
{
    private Singleton() {} // Private constructor
    private static Singleton instance;

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
