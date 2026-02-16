# AWS Cognito Hexagonal Microservice

This project illustrates a Spring Boot microservice connected to AWS Cognito using Hexagonal Architecture.

## Prerequisites

- Java 21
- Gradle (Wrapper included if generated, otherwise use local Gradle)
- AWS Account with Cognito User Pool

## Configuration

Update `src/main/resources/application.properties` with your AWS credentials and Cognito User Pool ID.

```properties
aws.region=us-east-1
aws.cognito.client-id=YOUR_COGNITO_CLIENT_ID
```

## Build and Run

```bash
# Build
./gradlew clean build

# Run
./gradlew bootRun
```

## API Documentation

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- Actuator Health: `http://localhost:8080/actuator/health`

## Architecture

- **Domain**: `com.example.cognito.domain` (Core business logic and models)
- **Application**: `com.example.cognito.application` (Use cases and ports)
- **Infrastructure**: `com.example.cognito.infrastructure` (Adapters for Web and AWS)
