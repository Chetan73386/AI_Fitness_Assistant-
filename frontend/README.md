# Frontend - React.js Application

## Overview
This is the React frontend for the FitAI fitness assistant application.

## Features
- User authentication and registration
- Fitness activity tracking
- Health metrics monitoring (BMI, calories, water intake, sleep)
- Goal management
- AI chatbot integration
- Responsive design

## Project Structure
```
src/
├── components/        # Reusable React components
├── pages/            # Page components for different routes
├── services/         # API services and utilities
├── styles/           # CSS stylesheets
├── App.js            # Main App component
└── index.js          # Entry point
```

## Installation
```bash
npm install
```

## Development
```bash
npm start
```

The application will open at `http://localhost:3000`

## Build
```bash
npm run build
```

## Testing
```bash
npm test
```

## Component Structure

### Pages
- **Dashboard**: Main landing page with overview
- **Login**: User login page
- **Register**: User registration page
- **FitnessTracker**: Track fitness activities
- **HealthMetrics**: View health metrics
- **Goals**: Manage health goals

### Components
- **Navigation**: Top navigation bar
- **ChatBot**: AI assistant chatbot interface

## API Integration

The frontend communicates with the backend Spring Boot API at:
```
http://localhost:8080/api/v1
```

All API calls are made using the axios library via services in the `services/` directory.

## Styling
- Uses CSS for styling
- Responsive design with flexbox and grid
- Mobile-first approach

## Dependencies
- react: ^18.2.0
- react-dom: ^18.2.0
- react-router-dom: ^6.8.0
- axios: ^1.3.2
- react-scripts: 5.0.1
