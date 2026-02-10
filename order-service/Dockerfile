FROM eclipse-temurin:21-jdk

WORKDIR /app

# Copy Maven wrapper files first (important for caching)
COPY .mvn .mvn
COPY mvnw pom.xml ./

# Make sure the wrapper is executable
RUN chmod +x mvnw

# Copy source code
COPY src ./src

# Build (skip tests)
RUN ./mvnw clean package -DskipTests

EXPOSE 8080

CMD ["java", "-jar", "target/order-service-0.0.1-SNAPSHOT.jar"]