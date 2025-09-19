package DesignPatternInMS;

public class HowToSecureMS
{
//    1. Authentication and Authorization
//          Authentication ➔ Who are you? (checking identity — like login)
//          Authorization ➔ What are you allowed to do? (checking permissions)

//    2. Use Spring Security
//      In Spring Boot Microservices:
//      Add spring-boot-starter-security dependency.
//      Configure login, token, roles, etc.

//    3. API Gateway Security
//      Microservices are often behind a Gateway (like Spring Cloud.Cloud Gateway).
//      Gateway checks all requests (like a watchman 👮).
//      You can apply security at Gateway instead of each microservice.

//    4. Service-to-Service Security
//      When microservices talk to each other:
//      They should trust each other.
//      Use Mutual TLS (both service share certificates).
//      Or use internal tokens (each service verifies the identity of another service).

//    5. Other Security Best Practices
//      🔒 Use HTTPS (secure communication).
//      🔒 Validate inputs (avoid attacks like SQL Injection).
//      🔒 Set proper CORS policies (Control, who can call your APIs).
//      🔒 Use Rate Limiting (to prevent abuse).
}
