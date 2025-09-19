package DesignPatternInMS;

public class DesignPatternsInMicroServices
{
//    1. API Gateway Pattern:
//          An API Gateway acts as an entry point for clients to access microservices.
//          It Helps with authentication, request routing, and load balancing.
//          Benefits: Reduces direct dependency between clients and microservices.

//    2. Circuit Breaker Pattern:
//          Prevents cascading failures when a microservice is slowed or down.
//          If a service fails, it temporarily opens the circuit and redirects requests.
//          eg: Using Resilience4j Circuit Breaker.

//    3. Service Discovery Pattern:
//          Helps microservices discover each other dynamically instead of hard coding URLs.
//          Commonly implemented using Eureka Server (Spring Cloud.Cloud Netflix).
//          Benefits: Enables dynamic scaling and load balancing.

//    4. Saga Pattern:
//          Ensures data consistency across multiple microservices in a distributed transaction.
//          Example:

//                  Choreography-Based Saga (Using Kafka)
//                  Order Service sends an Order Created event.
//                  Payment Service listens and processes the payment.
//                  If payment is successful, Inventory Service reserves stock.
//                  If any step fails, compensating transactions are triggered.

}
