# FitAI – AI-Powered Fitness Assistant and Health Tracking Application

## Project Overview

FitAI is a comprehensive web-based AI-powered fitness assistant that helps users track their fitness activities, monitor health metrics, set fitness goals, and receive personalized AI-generated recommendations through an intelligent chatbot.

## Problem Statement

Many people struggle to maintain a healthy lifestyle due to:
- Inconsistent fitness activity tracking
- Difficulty understanding health metrics
- Lack of personalized fitness advice
- Motivation challenges

FitAI provides a centralized platform to address these issues with comprehensive health tracking and AI-powered guidance.

## Project Objectives

- Track various fitness activities (walking, running, cycling, gym workouts, yoga)
- Calculate BMI and calorie burn metrics
- Monitor water intake and sleep patterns
- Set and manage health goals
- Provide AI-powered fitness recommendations
- Offer chatbot assistance for health-related queries

## Technology Stack

| Layer | Technology |
|-------|-----------|
| **Frontend** | React.js |
| **Backend** | Java Spring Boot |
| **Database** | MySQL |
| **API Testing** | Postman |
| **Version Control** | Git & GitHub |
| **Build Tool** | Maven |
| **ORM** | Spring Data JPA / Hibernate |

## Project Architecture

```
┌──────────────────┐
│   React Frontend │
└──────────────────┘
         │
         │ REST API
         │
┌──────────────────┐
│ Spring Boot App  │
└──────────────────┘
         │
         │ Hibernate
         │
┌──────────────────┐
│    MySQL DB      │
└──────────────────┘
```

## Main Modules

### 1. User Management
**Features:**
- User Registration
- Login Authentication
- Profile Update
- Password Change

**Data Stored:**
- Name, Age, Gender
- Height, Weight

### 2. Fitness Tracking Module
**Tracks:**
- Walking
- Running
- Cycling
- Gym Workouts
- Yoga

**Stores:**
- Duration
- Distance
- Calories Burned

### 3. BMI Calculator
**Formula:** BMI = Weight / Height²

**Output Categories:**
- Underweight
- Normal
- Overweight
- Obese

### 4. Water Intake Tracker
**Features:**
- Add water intake entries
- Set daily goals
- View progress

### 5. Sleep Tracking
**Tracks:**
- Sleep Time
- Wake Time
- Total Hours

**Reports:**
- Daily Sleep Analytics
- Weekly Sleep Trends

### 6. Goal Management
**Goal Types:**
- Weight Loss
- Weight Gain
- Daily Steps
- Water Intake Goals

### 7. AI Fitness Assistant (Main Feature)
**Chatbot Capabilities:**
- Personalized fitness recommendations based on user profile
- Activity-based advice
- Health metric interpretations
- Motivational support

**Example Interactions:**
```
User: "I want to lose weight"
Bot: "Based on your BMI and activity level:
     • Walk 8000 steps daily
     • Drink 3 liters of water
     • Sleep at least 7 hours
     • Reduce sugary drinks"

User: "How many calories are burned by jogging?"
Bot: "Jogging for 30 minutes burns approximately 250-350 calories 
     depending on body weight."
```

## Project Structure

```
MCA_Project/
├── frontend/                 # React.js application
│   ├── public/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   ├── App.js
│   │   └── index.js
│   ├── package.json
│   └── README.md
├── backend/                  # Spring Boot application
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/fitai/
│   │   │   │   ├── FitaiApplication.java
│   │   │   │   ├── controller/
│   │   │   │   ├── service/
│   │   │   │   ├── repository/
│   │   │   │   ├── model/
│   │   │   │   ├── config/
│   │   │   │   └── util/
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   ├── pom.xml
│   └── README.md
├── docs/                     # Documentation
│   ├── API_DOCUMENTATION.md
│   ├── DATABASE_SCHEMA.md
│   └── SETUP_GUIDE.md
├── README.md                 # This file
├── .gitignore
└── SETUP_INSTRUCTIONS.md
```

## Getting Started

### Prerequisites
- Node.js (v14+) and npm
- Java JDK 11 or higher
- Maven 3.6+
- MySQL 8.0+
- Git

### Frontend Setup
1. Navigate to the frontend directory:
   ```bash
   cd frontend
   ```
2. Install dependencies:
   ```bash
   npm install
   ```
3. Start the development server:
   ```bash
   npm start
   ```

### Backend Setup
1. Navigate to the backend directory:
   ```bash
   cd backend
   ```
2. Configure MySQL connection in `src/main/resources/application.yml`
3. Build the project:
   ```bash
   mvn clean install
   ```
4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

## Features & Advantages

✅ Modern Full-Stack Project  
✅ Uses Java + Spring Boot + React  
✅ Demonstrates Database Design  
✅ REST API Development  
✅ Includes AI Feature (Chatbot)  
✅ Comprehensive Health Tracking  

## Future Enhancements

- Voice Assistant Integration
- Mobile App Version
- Smartwatch Integration
- Diet Recommendation System
- Exercise Video Suggestions
- AI Meal Planner
- Social Features (Friends, Leaderboards)
- Push Notifications
- Advanced Analytics Dashboard

## Project Timeline

| Phase | Duration |
|-------|----------|
| Planning & Design | Week 1-2 |
| Backend Development | Week 3-4 |
| Frontend Development | Week 3-4 |
| Integration & Testing | Week 5 |
| Deployment & Documentation | Week 6 |

## Team Roles

- **Backend Developer:** Spring Boot, Database Design, REST APIs
- **Frontend Developer:** React UI/UX, Component Development
- **Full-Stack:** API Integration, Testing, Deployment
- **DevOps:** Database Setup, Server Configuration

## Testing Strategy

- **Unit Tests:** JUnit for backend, Jest for frontend
- **API Testing:** Postman collections
- **Integration Testing:** TestContainers
- **UI Testing:** React Testing Library

## Deployment

- **Backend:** Docker + AWS/Azure
- **Frontend:** Vercel/Netlify
- **Database:** Managed MySQL Service
- **API Gateway:** AWS API Gateway / Azure API Management

## Contributing

1. Create a feature branch
2. Make your changes
3. Commit with descriptive messages
4. Push to GitHub
5. Create a Pull Request

## License

This project is created for educational purposes.

## Contact & Support

For questions or issues, please create an issue on GitHub or contact the project team.

---

**Last Updated:** 2026-06-15  
**Version:** 1.0.0
