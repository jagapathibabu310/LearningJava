package SpringBoot;

public class Transactional
{
/*
    What is @Transactional?
      It’s an annotation in Spring used to manage database transactions automatically.


      @Transactional
      public void updateUser() {
          DB operations here
      }
      When you put @Transactional on a method, Spring:

          Opens a transaction at the beginning
          Executes all DB operations inside its
          Commits if everything is OK
          Rolls back if any exception occurs


    🌐 1. Local Transaction
    ✅ Definition:
                  A local transaction is confined to a single resource — like one database or one data source.

     💡 Real-time Example:
          You're using MySQL in your Spring Boot app, and all the operations (insert/update/delete)
          happen within the same DB. Springboot +your DB

    🌍 2. Global (Distributed) Transaction
      ✅ Definition:
                  A global transaction involves multiple systems or resources, like:

                  2 different databases (e.g., MySQL + MongoDB)
                  DB + message queue (e.g., Kafka, RabbitMQ)
                  Microservices calling each other
                  You need a coordinator (like JTA, Atomikos, or Saga pattern) to ensure consistency.

  💡 Real-time Example:
          Jaan's app creates an order in MySQL and sends a message to Kafka:

 */

}
