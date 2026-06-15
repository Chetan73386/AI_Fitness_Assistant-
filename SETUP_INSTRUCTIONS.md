# FitAI Project Setup Instructions

## Quick Start Guide

### System Requirements
- Node.js 14+ and npm
- Java JDK 11+
- Maven 3.6+
- MySQL 8.0+
- Git

### Step 1: Database Setup

```sql
CREATE DATABASE IF NOT EXISTS fitai_db;
```

### Step 2: Backend Setup

```bash
cd backend

# Update database credentials in src/main/resources/application.yml if needed
# Default: username=root, password=root

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

Backend will be available at: `http://localhost:8080/api/v1`

### Step 3: Frontend Setup

```bash
cd frontend

# Install dependencies
npm install

# Start the development server
npm start
```

Frontend will open at: `http://localhost:3000`

---

## Project Architecture Overview

```
┌─────────────────────────────────────┐
│     React Frontend (Port 3000)      │
│   - Dashboard                       │
│   - Fitness Tracker                 │
│   - Health Metrics                  │
│   - Goal Management                 │
│   - AI Chatbot                      │
└────────────────┬────────────────────┘
                 │
            REST API
                 │
┌────────────────▼────────────────────┐
│  Spring Boot Backend (Port 8080)    │
│   - REST Controllers                │
│   - Business Logic Services         │
│   - Data Access Layer (JPA)         │
│   - Utility Classes                 │
└────────────────┬────────────────────┘
                 │
           Hibernate ORM
                 │
┌────────────────▼────────────────────┐
│      MySQL Database (Port 3306)     │
│   - Users Table                     │
│   - Fitness Activities              │
│   - Health Metrics                  │
│   - Goals                           │
└─────────────────────────────────────┘
```

---

## Key Technologies

| Component | Technology |
|-----------|-----------|
| Frontend | React.js 18.2 |
| Backend | Spring Boot 2.7.15 |
| Database | MySQL 8.0 |
| ORM | Hibernate/Spring Data JPA |
| Build Tool | Maven |
| Language | Java 11, JavaScript |
| Package Manager | npm |

---

## Features Implemented

✅ User Authentication (Register/Login)
✅ Fitness Activity Tracking
✅ Health Metrics Monitoring (BMI, Water Intake, Sleep)
✅ Goal Management
✅ BMI Calculator with Categories
✅ Calorie Estimation
✅ API Integration (REST)
✅ Responsive UI Design
✅ CORS Configuration
✅ Database Design with Relationships

---

## File Structure

```
MCA_Project/
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── components/        (Navigation, ChatBot)
│   │   ├── pages/            (Dashboard, Login, Register, etc.)
│   │   ├── services/         (API Services)
│   │   ├── styles/           (CSS files)
│   │   ├── App.js
│   │   └── index.js
│   ├── package.json
│   └── README.md
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/fitai/
│   │   │   │   ├── controller/
│   │   │   │   ├── service/
│   │   │   │   ├── repository/
│   │   │   │   ├── model/
│   │   │   │   ├── dto/
│   │   │   │   ├── config/
│   │   │   │   ├── util/
│   │   │   │   └── FitaiApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   ├── pom.xml
│   └── README.md
├── docs/
│   ├── API_DOCUMENTATION.md
│   ├── DATABASE_SCHEMA.md
│   └── SETUP_GUIDE.md
├── README.md
└── .github/
    └── copilot-instructions.md
```

---

## API Endpoints Summary

### Users
- `POST /users/register` - Register user
- `POST /users/login` - Login user
- `GET /users/{id}` - Get user profile
- `PUT /users/{id}` - Update profile
- `DELETE /users/{id}` - Delete user

### Fitness
- `POST /fitness/activities?userId={id}` - Log activity
- `GET /fitness/activities?userId={id}` - Get activities
- `DELETE /fitness/activities/{id}` - Delete activity

### Health
- `POST /health/metrics?userId={id}` - Record metrics
- `GET /health/metrics?userId={id}` - Get metrics
- `POST /health/bmi` - Calculate BMI

### Goals
- `POST /goals?userId={id}` - Create goal
- `GET /goals?userId={id}` - Get goals
- `PUT /goals/{id}` - Update goal
- `DELETE /goals/{id}` - Delete goal

---

## Running Tests

### Backend Tests
```bash
cd backend
mvn test
```

### Frontend Tests
```bash
cd frontend
npm test
```

---

## Building for Production

### Backend
```bash
cd backend
mvn clean package
# JAR file: target/fitai-backend-1.0.0.jar
```

### Frontend
```bash
cd frontend
npm run build
# Production build: build/
```

---

## Troubleshooting

### Backend won't start
- Check MySQL is running
- Verify database exists: `fitai_db`
- Check credentials in `application.yml`
- Check port 8080 is not in use

### Frontend won't start
- Delete `node_modules` and run `npm install` again
- Check port 3000 is not in use
- Verify Node.js version: `node --version`

### Cannot connect frontend to backend
- Verify backend is running on `http://localhost:8080`
- Check CORS configuration in `CorsConfig.java`
- Check API URL in frontend services

---

## Next Development Steps

1. ✅ Project structure created
2. ✅ Frontend framework set up
3. ✅ Backend API implemented
4. ✅ Database schema designed
5. **TODO:** Implement JWT authentication
6. **TODO:** Add file upload for user profile images
7. **TODO:** Implement AI chatbot responses
8. **TODO:** Add push notifications
9. **TODO:** Create admin dashboard
10. **TODO:** Deploy to cloud (Azure/AWS)

---

## Documentation

- Frontend Details: See [frontend/README.md](frontend/README.md)
- Backend Details: See [backend/README.md](backend/README.md)
- API Reference: See [docs/API_DOCUMENTATION.md](docs/API_DOCUMENTATION.md)
- Database Schema: See [docs/DATABASE_SCHEMA.md](docs/DATABASE_SCHEMA.md)
- Setup Guide: See [docs/SETUP_GUIDE.md](docs/SETUP_GUIDE.md)

---

**Last Updated:** 2026-06-15  
**Version:** 1.0.0
