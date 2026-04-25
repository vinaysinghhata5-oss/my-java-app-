# My Java App

A simple Java Maven application with Jenkins CI/CD pipeline using Docker.

## Run Locally
```bash
mvn clean package
java -jar target/my-java-app-1.0-SNAPSHOT.jar
```

## Run with Docker
```bash
docker build -t my-java-app .
docker run -p 9090:8080 my-java-app
```
