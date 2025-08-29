# Spring Events

A demonstration project showcasing Spring Boot's event-driven architecture with asynchronous processing capabilities. This project demonstrates how to publish and handle application events using Spring's `ApplicationEventPublisher` and `@EventListener` annotations.

## 📋 Project Overview

Spring Events is a multi-module Maven project that demonstrates:
- **Event Publishing**: Publishing custom events using Spring's event system
- **Event Handling**: Synchronous and asynchronous event listeners
- **Multi-module Architecture**: Clean separation of concerns with business logic and application runner
- **RESTful API**: Web endpoints to trigger event processing
- **Monitoring**: Spring Actuator endpoints for application health and metrics

## 🏗️ Project Structure

```
spring_events/
├── pom.xml                 # Parent POM with module definitions
├── README.md              # This file
├── HELP.md               # Spring Boot generated help
├── mvnw                  # Maven wrapper script
├── mvnw.cmd             # Maven wrapper for Windows
├── logic/              # Business Logic Module
│   ├── pom.xml
│   └── src/
│       ├── main/java/com/matheusalpe/spring_events/logic/
│       │   ├── controller/
│       │   │   └── JobController.java      # REST API endpoints
│       │   ├── service/
│       │   │   └── JobService.java         # Business service layer
│       │   ├── listener/
│       │   │   └── JobListener.java        # Event listeners
│       │   └── model/
│       │       └── Job.java                # Job entity model
│       └── test/                           # Unit tests
└── runner/             # Application Runner Module
    ├── pom.xml
    └── src/
        ├── main/
        │   ├── java/com/matheusalpe/spring_events/runner/
        │   │   └── SpringEventsApplication.java  # Main application class
        │   └── resources/
        │       └── application.properties         # Application configuration
        └── test/                                  # Integration tests
```

## 🔧 Technology Stack

- **Java**: 17
- **Spring Boot**: 3.5.5
- **Spring Framework**: Event-driven architecture
- **Maven**: Dependency management and build tool
- **Spring Web**: RESTful web services
- **Spring Actuator**: Application monitoring and management
- **JUnit 5**: Unit testing
- **Mockito**: Mocking framework for tests
- **SLF4J**: Logging framework

## 📦 Modules Description

### Logic Module (`logic/`)
Contains the core business logic and functionality:
- **JobController**: REST endpoints for job management
- **JobService**: Business service for publishing and processing events
- **JobListener**: Event listeners with both sync and async processing
- **Job**: Domain model representing a job with id, type, payload, and timestamp

### Runner Module (`runner/`)
The main application module that:
- Bootstraps the Spring Boot application
- Configures component scanning across all modules
- Enables asynchronous processing with `@EnableAsync`
- Provides application configuration via `application.properties`

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6+ (or use the included Maven wrapper)

### Running the Application

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd spring_events
   ```

2. **Build the project**:
   ```bash
   ./mvnw clean install
   ```

3. **Run the application**:
   ```bash
   ./mvnw spring-boot:run -pl runner
   ```
   
   Or alternatively:
   ```bash
   cd runner
   ../mvnw spring-boot:run
   ```

4. **Using Java directly**:
   ```bash
   java -jar runner/target/spring_events-runner-0.0.1-SNAPSHOT.jar
   ```

The application will start on `http://localhost:8080`

### Running Tests

```bash
# Run all tests
./mvnw test

# Run tests for specific module
./mvnw test -pl logic
./mvnw test -pl runner
```

## 🌐 API Endpoints

### Job Management
- **POST** `/jobs/publish`
  - **Parameters**:
    - `type` (String): Event type identifier
    - `payload` (String): Event payload data
  - **Description**: Creates and publishes a new job event
  - **Example**:
    ```bash
    curl -X POST "http://localhost:8080/jobs/publish?type=PROCESS_DATA&payload=sample-data"
    ```

### Actuator Endpoints
- **GET** `/actuator/health` - Application health status
- **GET** `/actuator/info` - Application information
- **GET** `/actuator/metrics` - Application metrics
- **GET** `/actuator/env` - Environment properties
- **GET** `/actuator/beans` - Spring beans information
- **GET** `/actuator/configprops` - Configuration properties

## 🔄 Event Flow

1. **Event Publishing**: When a job is published via the REST API:
   - `JobController` receives the request
   - `JobService.publish()` creates a new `Job` object
   - The job is published as an event using `ApplicationEventPublisher`
   - `JobService.process()` publishes the job ID as a separate event

2. **Event Handling**: Three different listeners process the events:
   - **`handleJob(Job)`**: Synchronous processing of the complete job object
   - **`processJobId(String)`**: Synchronous processing of job ID (2-second simulation)
   - **`asyncProcessJobId(String)`**: Asynchronous processing of job ID (3-second simulation)

3. **Asynchronous Processing**: The `@Async` annotation enables non-blocking event processing

## 🔍 Key Features

### Event-Driven Architecture
- Demonstrates loose coupling between components
- Showcases Spring's built-in event system
- Multiple listeners can handle the same event

### Asynchronous Processing
- Uses `@EnableAsync` and `@Async` for non-blocking operations
- Simulates long-running processes without blocking the main thread

### Multi-Module Design
- Clear separation of concerns
- Business logic isolated in `logic` module
- Application configuration in `runner` module

### Monitoring and Observability
- Spring Actuator endpoints for health checks and metrics
- Comprehensive logging throughout the application

## 🛠️ Development

### Building Individual Modules
```bash
# Build logic module only
./mvnw clean install -pl logic

# Build runner module only
./mvnw clean install -pl runner
```

### IDE Setup
The project can be imported into any IDE that supports Maven projects. The main class for running the application is:
```
com.matheusalpe.spring_events.runner.SpringEventsApplication
```

### Configuration
Application configuration is located in:
- `runner/src/main/resources/application.properties`

Current configuration includes:
- Application name: `spring_events`
- Actuator endpoints exposure
- Health check details authorization

## 📚 Learning Objectives

This project demonstrates:
1. **Spring Events**: How to publish and handle application events
2. **Asynchronous Processing**: Using `@Async` for non-blocking operations
3. **Multi-module Maven Projects**: Organizing code into logical modules
4. **RESTful APIs**: Creating web endpoints with Spring Web
5. **Testing**: Unit testing with JUnit 5 and Mockito
6. **Application Monitoring**: Using Spring Actuator for observability

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is a demonstration/learning project. Please refer to the license file if available.
