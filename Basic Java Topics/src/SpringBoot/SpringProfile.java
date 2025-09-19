package SpringBoot;

public class SpringProfile
{
/*
    Spring Profiles allow you to define different configurations for different environments (like dev, test, prod).
    You can separate settings into different files and activate the right one at runtime without changing your code.

    Real-Time Example,
    You're building an e-commerce app:

    In dev, use a test payment gateway.
    In prod, use the real payment gateway.

    1. Create property files for each profile:

      Application-dev.properties
      server.port=8081
      spring.datasource.url=jdbc:mysql://localhost/dev_db

      Application-prod.properties
      server.port=8082
      spring.datasource.url=jdbc:mysql://prod-server/prod_db

      2. Activate a profile:
      In application.properties
      spring.profiles.active=dev

 */
}
