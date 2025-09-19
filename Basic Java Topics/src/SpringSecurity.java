public class SpringSecurity {

/*
    If we want see top ten securities go to this site https://owasp.org/www-project-top-ten/#
    ⇒ OWASP stands for the Open Web Application Security Project.

    If we add spring security dependency in pom, default it will simple login page the credentials are
    username ⇒ user
    password ⇒ verify in the console log there it will give unique password default.

    Filters:
        ⇒ the moment we add spring security in our project, basically all the request first it will go to the
          spring security, and then it verifies all the authentication and authorization. If it is yes, then
          the request goes to the dispatcher-servlets.

    After logout, every time we login we get different sessionID

    How to configure our own username and password:
        ⇒ first we need to go application.properties
            ⇒ spring.security.user.name = Jaan
            ⇒ spring.security.user.password = Jaan@310
        Drawbacks: here we are hard coding the password


     ⇒ Cross-Site Request Forgery (CSRF)
                if we want to access our gmail from unknown or malicious website, they can access our session ID,
                in that ID we have our data. This is called CSRF.
          GET - CSRF is not required, because here we are getting the data. Not changing or posting or deleting the data

          @EnableWebSecurity - to enable the security on the web


     What is Bcrypt:
                    it will store the passwords in encrypted hashing format and store in the DB instead of plain text.
                    Verify this link for Bcrypt https://www.browserling.com/tools/bcrypt

     @CrossOrigin → if we have two projects like front and backend and for these two projects, we have different ports,
                    so in that case we use @CrossOrigin(origin = "http://localhost:3000")
*/
}
