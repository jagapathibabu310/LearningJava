package SpringBoot;

public class ImplementAuthenticationAndAuthorization
{
/*
    We implement authentication and authorization using Spring Security. For simple use cases,
    we use in-memory authentication. For real-world apps, we use JWT tokens to authenticate
    users and define role-based access for APIs or UI pages using @PreAuthorize or URL-based security rules.

    Authentication	Verifying who the user is (e.g., login with username/password)
    Authorization	Verifying what the user is allowed to do (e.g., access admin page)

     For REST APIs – Use JWT (Advanced)
     Instead of sessions/cookies, use JWT tokens for authentication.
     On login → generate token
     On every request → validate token and extract roles
     Popular libraries: spring-security-oauth2, etc.

    Real-Time Use Case
      In a banking app:
      Customers log in → authenticated
      Customers can see their account details → authorized (role: USER)
      Admins can approve loans → authorized (role: ADMIN)

 */
}
