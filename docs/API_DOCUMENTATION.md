# API Documentation

## Base URL
```
http://localhost:8080/api/v1
```

## Authentication
Currently, the API uses basic authentication. All requests should include user ID as a query parameter.

## User Endpoints

### Register User
- **Endpoint:** `POST /users/register`
- **Description:** Register a new user
- **Request Body:**
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "age": 25,
  "gender": "M",
  "height": 175,
  "weight": 70
}
```
- **Response:** User object with ID

### Login
- **Endpoint:** `POST /users/login`
- **Description:** Authenticate user
- **Request Body:**
```json
{
  "email": "john@example.com",
  "password": "password123"
}
```
- **Response:** User object if credentials are valid

### Get User Profile
- **Endpoint:** `GET /users/{id}`
- **Description:** Retrieve user profile
- **Response:** User object

### Update User Profile
- **Endpoint:** `PUT /users/{id}`
- **Description:** Update user information
- **Request Body:**
```json
{
  "name": "Jane Doe",
  "age": 26,
  "gender": "F",
  "height": 165,
  "weight": 65
}
```
- **Response:** Updated user object

### Delete User
- **Endpoint:** `DELETE /users/{id}`
- **Description:** Delete user account
- **Response:** 204 No Content

## Fitness Activity Endpoints

### Log Activity
- **Endpoint:** `POST /fitness/activities?userId={id}`
- **Description:** Log a fitness activity
- **Request Body:**
```json
{
  "activityType": "Running",
  "duration": 30,
  "distance": 5.5,
  "caloriesBurned": 350
}
```
- **Response:** Created activity object

### Get User Activities
- **Endpoint:** `GET /fitness/activities?userId={id}`
- **Description:** Get all activities for a user (sorted by date, newest first)
- **Response:** Array of activity objects

### Get Activity Details
- **Endpoint:** `GET /fitness/activities/{id}`
- **Description:** Get specific activity
- **Response:** Activity object

### Delete Activity
- **Endpoint:** `DELETE /fitness/activities/{id}`
- **Description:** Delete an activity
- **Response:** 204 No Content

## Health Metrics Endpoints

### Record Health Metric
- **Endpoint:** `POST /health/metrics?userId={id}`
- **Description:** Record health metrics
- **Request Body:**
```json
{
  "waterIntake": 2.5,
  "waterGoal": 3.0,
  "sleepHours": 7.5
}
```
- **Response:** Created metric object

### Get User Metrics
- **Endpoint:** `GET /health/metrics?userId={id}`
- **Description:** Get all health metrics for a user
- **Response:** Array of metric objects

### Calculate BMI
- **Endpoint:** `POST /health/bmi`
- **Description:** Calculate BMI
- **Request Body:**
```json
{
  "height": 175,
  "weight": 70
}
```
- **Response:**
```json
{
  "bmi": 22.86,
  "category": "Normal"
}
```

### Delete Metric
- **Endpoint:** `DELETE /health/metrics/{id}`
- **Description:** Delete a health metric
- **Response:** 204 No Content

## Goal Endpoints

### Create Goal
- **Endpoint:** `POST /goals?userId={id}`
- **Description:** Create a new goal
- **Request Body:**
```json
{
  "goalType": "Weight Loss",
  "targetValue": "65 kg",
  "deadline": "2026-12-31"
}
```
- **Response:** Created goal object

### Get User Goals
- **Endpoint:** `GET /goals?userId={id}`
- **Description:** Get all goals for a user
- **Response:** Array of goal objects

### Get Active Goals
- **Endpoint:** `GET /goals/active?userId={id}`
- **Description:** Get all active goals for a user
- **Response:** Array of active goal objects

### Get Goal Details
- **Endpoint:** `GET /goals/{id}`
- **Description:** Get specific goal
- **Response:** Goal object

### Update Goal
- **Endpoint:** `PUT /goals/{id}`
- **Description:** Update goal information
- **Request Body:**
```json
{
  "progress": 25,
  "status": "ACTIVE"
}
```
- **Response:** Updated goal object

### Delete Goal
- **Endpoint:** `DELETE /goals/{id}`
- **Description:** Delete a goal
- **Response:** 204 No Content

## Response Codes

- **200 OK** - Request successful
- **201 Created** - Resource created successfully
- **204 No Content** - Request successful with no content to return
- **400 Bad Request** - Invalid request data
- **401 Unauthorized** - Authentication required
- **404 Not Found** - Resource not found
- **500 Internal Server Error** - Server error

## Error Response Format
```json
{
  "error": "Error message",
  "timestamp": "2026-06-15T10:30:00Z"
}
```

## Activity Types
- Walking
- Running
- Cycling
- Gym
- Yoga

## Goal Types
- Weight Loss
- Weight Gain
- Daily Steps
- Water Intake

## BMI Categories
- **Underweight:** BMI < 18.5
- **Normal:** 18.5 ≤ BMI < 25
- **Overweight:** 25 ≤ BMI < 30
- **Obese:** BMI ≥ 30

## Example Usage with curl

### Register User
```bash
curl -X POST http://localhost:8080/api/v1/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "age": 25,
    "gender": "M",
    "height": 175,
    "weight": 70
  }'
```

### Log Activity
```bash
curl -X POST "http://localhost:8080/api/v1/fitness/activities?userId=1" \
  -H "Content-Type: application/json" \
  -d '{
    "activityType": "Running",
    "duration": 30,
    "distance": 5.5
  }'
```

### Calculate BMI
```bash
curl -X POST http://localhost:8080/api/v1/health/bmi \
  -H "Content-Type: application/json" \
  -d '{
    "height": 175,
    "weight": 70
  }'
```
