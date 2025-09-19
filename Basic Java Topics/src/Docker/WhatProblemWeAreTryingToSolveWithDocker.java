package Docker;

public class WhatProblemWeAreTryingToSolveWithDocker {

/*   What is docker?
        Docker is a platform to achieve containerization

    We don't give container directly to the other team we just give the image,
    image is blueprint of container. One image contains multiple containers

    Note: if we want to package a jar of springboot application, first goto pom.xml file,
          and in the build section we need to this tag
          <filename>name of the jar, we can give whatever we want </filename>


    Commands:
    cp means copy

      docker pull "image name" - for pulling the image,
      docker run "image name" - for running the image
      docker ps - if you want to know which containers are currently running
      docker ps -a - it will show all the containers are running
      docker images - if you want to know which images are currently running
      docker rm "container ID" - if you want to remove the container
      docker rmi "image ID" - if you want to remove the images
      docker run -it "image ID" - if you want to run the images continuously

      Docker exec "container ID or name of container" ls-a - it will show all the folders inside this container
      docker exec "container ID or name of container" ls /tmp - if we want to access the particular
                                                                              folders inside this container

    If we want to add a jar from existing container, first we need to copy that jar
    e.g.: docker cp "path of that jar" "container name": "folder name"
          docker cp target/rest-demo.jar gifted_elbkyan:/tmp

    After we need to run this command to check, it is copied or not
          docker exec "container ID or name of container" ls /tmp

    After that, we need to create an image with this command
    docker commit "container name" "image name": "version" - docker commit gifted_elbkyan telusko/rest-demo:v1
   then run this docker command to check image created or not

    Docker run telusko/rest-demo:v1 - if we run this command it will run on Jshell, but we don't want this,
    we need to change a few things in command.
      docker commit --change='CMD ["java", "-jar", "/tem/rest-demo.jar"]' gifted_elbkyan telusko/rest-demo:v2
    After run -  docker run telusko/rest-demo:v2
    after running above command it runs successfully, but we won't access the 8080 port to resolve this
    run this command docker run -p 8080:8080 telusko/rest-demo:v2
*/

//    if you want more commands use 'docker help' it will give all


}
