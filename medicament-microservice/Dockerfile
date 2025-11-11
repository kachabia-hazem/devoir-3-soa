FROM openjdk:22-jdk-slim
LABEL "org.opencontainers.image.authors"="hazem.com"

# ✅ Installer curl
RUN apt-get update && \
    apt-get install -y curl && \
    rm -rf /var/lib/apt/lists/*

COPY target/medicament-microservice-0.0.1-SNAPSHOT.jar medicament-microservice-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java", "-jar", "medicament-microservice-0.0.1-SNAPSHOT.jar"]