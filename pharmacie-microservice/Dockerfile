#Start with a base image containing Java runtime
FROM openjdk:22-jdk-slim
#Information around who maintains the image
LABEL "org.opencontainers.image.authors"="hazem.com"
# Add the application's jar to the image
COPY target/pharmacie-microservice-0.0.1-SNAPSHOT.jar pharmacie-microservice-0.0.1-SNAPSHOT.jar
# execute the application
ENTRYPOINT ["java", "-jar", "pharmacie-microservice-0.0.1-SNAPSHOT.jar"]