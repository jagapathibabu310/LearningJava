package SpringBoot;

public class DependencyInjection
{
/*
    Dependency Injection is a pattern where Spring injects required objects into a class
    rather than the class creating them itself. It helps in writing loosely coupled,
    maintainable, and testable code. Constructor injection is generally preferred
    because it ensures dependencies are provided at object creation.

    Real-Life Analogy
      Imagine you ordering a pizza 🍕.
      Without DI: You grow wheat, make dough, cook it yourself.
      With DI: You just order it — and it gets delivered to you, ready to use.

    Why Use Dependency Injection?
      🔄 Loose Coupling – Easy to change or replace dependencies
      🔁 Reusability – Components can be reused
      🧪 Easier Testing – You can mock dependencies
      🔧 Better Maintainability

    Types of DI in Spring
      Constructor Injection (✅ Recommended)
      Setter Injection
      Field Injection (⚠️ Not recommended for testing)

    ✅ What is Field-Level Dependency Injection?
       It's when Spring injects a dependency directly into a class field (variable)
       using the @Autowired annotation without using a constructor or setter method.
          ✅ Pros:
              Simple and quick.
              Less boilerplate code (no need for constructors or setters).

 */
}
