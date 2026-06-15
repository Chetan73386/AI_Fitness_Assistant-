# Backend - Spring Boot Application

## Overview
This is the Spring Boot backend for the FitAI fitness assistant application.

## Technologies Used
- Spring Boot 2.7.15
- Spring Data JPA
- Hibernate ORM
- MySQL Database
- Maven Build Tool
- Java 11

## Project Structure
```
src/
├── main/
│   ├── java/com/fitai/
│   │   ├── FitaiApplication.java     # Spring Boot entry point
│   │   ├── controller/               # REST controllers
│   │   ├── service/                  # Business logic
│   │   ├── repository/               # Data access layer
│   │   ├── model/                    # Entity classes
│   │   ├── dto/                      # Data transfer objects
│   │   ├── config/                   # Configuration classes
│   │   └── util/                     # Utility classes
│   └── resources/
│       └── application.yml           # Configuration file
└── test/
    └── java/com/fitai/               # Unit tests
```

## Entity Models

### User
- id, name, email, password, age, gender, height, weight
- Timestamps: createdAt, updatedAt

### FitnessActivity
- id, userId, activityType, duration, distance, caloriesBurned
- Timestamps: activityDate, createdAt

### HealthMetric
- id, userId, waterIntake, waterGoal, sleepHours, recordDate
- Timestamps: createdAt

### Goal
- id, userId, goalType, targetValue, deadline, progress, status
- Timestamps: createdAt, updatedAt

## API Endpoints

### Users
- `POST /api/v1/users/register` - Register new user
- `POST /api/v1/users/login` - User login
- `GET /api/v1/users/{id}` - Get user by ID
- `PUT /api/v1/users/{id}` - Update user
- `DELETE /api/v1/users/{id}` - Delete user

### Fitness Activities
- `POST /api/v1/fitness/activities?userId={id}` - Log activity
- `GET /api/v1/fitness/activities?userId={id}` - Get user activities
- `GET /api/v1/fitness/activities/{id}` - Get activity by ID
- `DELETE /api/v1/fitness/activities/{id}` - Delete activity

### Health Metrics
- `POST /api/v1/health/metrics?userId={id}` - Record metric
- `GET /api/v1/health/metrics?userId={id}` - Get user metrics
- `POST /api/v1/health/bmi` - Calculate BMI
- `DELETE /api/v1/health/metrics/{id}` - Delete metric

### Goals
- `POST /api/v1/goals?userId={id}` - Create goal
- `GET /api/v1/goals?userId={id}` - Get user goals
- `GET /api/v1/goals/active?userId={id}` - Get active goals
- `GET /api/v1/goals/{id}` - Get goal by ID
- `PUT /api/v1/goals/{id}` - Update goal
- `DELETE /api/v1/goals/{id}` - Delete goal

## Database Configuration

Default configuration in `application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/fitai_db?useSSL=false&serverTimezone=UTC
    username: root
    password: root
  jpa:
    hibernate:
      ddl-auto: update
```

## Build and Run

### Build
```bash
mvn clean install
```

### Run
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080/api/v1`

### Run Tests
```bash
mvn test
```

## Dependencies

### Core
- spring-boot-starter-web
- spring-boot-starter-data-jpa
- spring-boot-starter-validation
- mysql-connector-java

### Utilities
- lombok (reduces boilerplate code)
- gson (JSON processing)
- jjwt (JWT authentication - optional)

### Testing
- spring-boot-starter-test
- junit
- testcontainers (integration testing)

## Features

1. **User Management**
   - Registration with email validation
   - Login authentication
   - Profile management

2. **Fitness Tracking**
   - Log various activities
   - Automatic calorie calculation
   - Activity history

3. **Health Metrics**
   - BMI calculation
   - Water intake tracking
   - Sleep monitoring

4. **Goal Management**
   - Create and track goals
   - Progress monitoring
   - Goal status management

## Utilities

- **BMICalculator**: Calculates BMI and returns health category
- **CalorieCalculator**: Estimates calories burned based on activity type

## Services

- **UserService**: User registration, login, profile management
- **FitnessActivityService**: Activity logging and retrieval
- **HealthMetricService**: Health data recording
- **GoalService**: Goal CRUD operations

## CORS Configuration

Configured to accept requests from `http://localhost:3000` (React frontend)

## Future Enhancements

- JWT Authentication
- Role-based Access Control
- Advanced Analytics
- Caching with Redis
- Message Queue Integration
- Microservices Architecture
- API Documentation (Swagger/OpenAPI)
