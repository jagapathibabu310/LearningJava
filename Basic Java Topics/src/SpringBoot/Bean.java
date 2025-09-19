package SpringBoot;

public class Bean
{
/*
    What is Bean?
          A Bean is just a normal Java object that Spring manages for you.
          Spring creates, configures, and controls the object for you automatically.

      In simple words:
          "Bean = Object managed by Spring container"

    🎯 Why use Beans?
          Because you don't want to manually create objects everywhere!
          Spring creates them once and gives you the same or fresh object whenever you need it — cleaner,
          faster, and safer!

    How many ways to create Bean?
      @Component - it will create the bean of that class.
      @Configuration- if we use configuration, we need to use @Bean on top of methods.
      @Service, @Controller, @Repository

    Default Scope: Singleton
      Spring creates only one object (bean) per Spring container.
      It will be created when the application starts and destroyed when the app stops.

 */
}
