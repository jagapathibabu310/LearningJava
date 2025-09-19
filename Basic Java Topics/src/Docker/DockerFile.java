package Docker;

public class DockerFile {

/*
    About docker file:
        Why: every time we run commands manually, to solve this problem, we use a docker file

        First, we need to create a docker file in our project. After we need to use below commands in a docker file

        FROM openjdk:22-jdk- we can give whatever jdk version we want.
        ADD target/rest-demo.jar rest-demo.jar - add means copy
        ENTRYPOINT ["java", "-jar", "/tem/rest-demo.jar"]


        After done with a docker file, we need to run below commands.
        - Docker build -t telusko/rest-demo:v3. Here t means tag like v1, v2, v3. After v3 dot we can give directory
            if we want otherwise we build on the same directory
          for confirming the image to run → docker images
          then run → docker run -p 8080:8080 'image id or image tag' ⇒ docker run -p 8080:8080 'telusko/rest-demo:v3'

           If we want to run multiple containers, use
                 docker compose up --build
                  docker compose down


 */

}
