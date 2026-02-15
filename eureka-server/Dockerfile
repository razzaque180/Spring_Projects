FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY target/eureka-server-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8761
ENTRYPOINT ["java", "-jar", "app.jar"]


# working inside
#1. Use an official lightweight JDK base image
#2. Set working directory insde the container
#3. Copy the JAR file from target/ into container rename into app.jar
#4. Expose the port your app runs on Expose port
#5. Command to run your application jar file