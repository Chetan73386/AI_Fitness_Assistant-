# Database Schema

## Database Name
```
fitai_db
```

## Tables

### users
Stores user information and authentication details.

```sql
CREATE TABLE users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(255) NOT NULL,
  email VARCHAR(255) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  age INT NOT NULL,
  gender VARCHAR(10) NOT NULL,
  height DOUBLE NOT NULL,
  weight DOUBLE NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

**Columns:**
- `id`: Unique user identifier
- `name`: Full name of the user
- `email`: Email address (unique)
- `password`: Encrypted password
- `age`: User age in years
- `gender`: Gender (M/F/O)
- `height`: Height in centimeters
- `weight`: Weight in kilograms
- `created_at`: Account creation timestamp
- `updated_at`: Last profile update timestamp

---

### fitness_activities
Records user fitness activities and workouts.

```sql
CREATE TABLE fitness_activities (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL,
  activity_type VARCHAR(50) NOT NULL,
  duration INT NOT NULL,
  distance DOUBLE,
  calories_burned DOUBLE,
  activity_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  INDEX idx_user_id (user_id),
  INDEX idx_activity_date (activity_date)
);
```

**Columns:**
- `id`: Unique activity identifier
- `user_id`: Reference to user
- `activity_type`: Type of activity (Walking, Running, Cycling, Gym, Yoga)
- `duration`: Duration in minutes
- `distance`: Distance in kilometers (optional)
- `calories_burned`: Estimated calories burned
- `activity_date`: When the activity occurred
- `created_at`: When the record was created

---

### health_metrics
Tracks health metrics like water intake and sleep.

```sql
CREATE TABLE health_metrics (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL,
  water_intake DOUBLE NOT NULL,
  water_goal DOUBLE NOT NULL,
  sleep_hours DOUBLE NOT NULL,
  record_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  INDEX idx_user_id (user_id),
  INDEX idx_record_date (record_date)
);
```

**Columns:**
- `id`: Unique metric identifier
- `user_id`: Reference to user
- `water_intake`: Water consumed in liters
- `water_goal`: Daily water intake goal in liters
- `sleep_hours`: Hours of sleep
- `record_date`: Date of record
- `created_at`: When the record was created

---

### goals
Stores user fitness and health goals.

```sql
CREATE TABLE goals (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL,
  goal_type VARCHAR(50) NOT NULL,
  target_value VARCHAR(255) NOT NULL,
  deadline DATE NOT NULL,
  progress DOUBLE DEFAULT 0,
  status VARCHAR(20) DEFAULT 'ACTIVE',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  INDEX idx_user_id (user_id),
  INDEX idx_deadline (deadline)
);
```

**Columns:**
- `id`: Unique goal identifier
- `user_id`: Reference to user
- `goal_type`: Type of goal (Weight Loss, Weight Gain, Daily Steps, Water Intake)
- `target_value`: Target value/description
- `deadline`: Goal deadline date
- `progress`: Progress percentage (0-100)
- `status`: Goal status (ACTIVE, COMPLETED, FAILED)
- `created_at`: When goal was created
- `updated_at`: Last updated timestamp

---

## Relationships

1. **users ← fitness_activities**: One user has many activities
2. **users ← health_metrics**: One user has many health metrics
3. **users ← goals**: One user has many goals

All foreign keys have `ON DELETE CASCADE` to automatically delete related records when a user is deleted.

---

## Indexes

Indexes are created on frequently queried columns:
- `fitness_activities.user_id`
- `fitness_activities.activity_date`
- `health_metrics.user_id`
- `health_metrics.record_date`
- `goals.user_id`
- `goals.deadline`

---

## Database Creation Script

```sql
-- Create database
CREATE DATABASE IF NOT EXISTS fitai_db;
USE fitai_db;

-- Create users table
CREATE TABLE users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(255) NOT NULL,
  email VARCHAR(255) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  age INT NOT NULL,
  gender VARCHAR(10) NOT NULL,
  height DOUBLE NOT NULL,
  weight DOUBLE NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create fitness_activities table
CREATE TABLE fitness_activities (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL,
  activity_type VARCHAR(50) NOT NULL,
  duration INT NOT NULL,
  distance DOUBLE,
  calories_burned DOUBLE,
  activity_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  INDEX idx_user_id (user_id),
  INDEX idx_activity_date (activity_date)
);

-- Create health_metrics table
CREATE TABLE health_metrics (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL,
  water_intake DOUBLE NOT NULL,
  water_goal DOUBLE NOT NULL,
  sleep_hours DOUBLE NOT NULL,
  record_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  INDEX idx_user_id (user_id),
  INDEX idx_record_date (record_date)
);

-- Create goals table
CREATE TABLE goals (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL,
  goal_type VARCHAR(50) NOT NULL,
  target_value VARCHAR(255) NOT NULL,
  deadline DATE NOT NULL,
  progress DOUBLE DEFAULT 0,
  status VARCHAR(20) DEFAULT 'ACTIVE',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  INDEX idx_user_id (user_id),
  INDEX idx_deadline (deadline)
);
```

---

## Data Types Used

- `BIGINT`: Large integers (user IDs, activity IDs)
- `VARCHAR`: Variable-length strings
- `INT`: 32-bit integers (age, duration)
- `DOUBLE`: Double precision floating point (height, weight, calories)
- `DATE`: Date values (deadline)
- `TIMESTAMP`: Date and time values (automatic timestamps)

---

## Constraints

1. **Primary Keys**: Each table has a primary key for unique identification
2. **Foreign Keys**: Referential integrity maintained with CASCADE delete
3. **Unique Constraints**: Email must be unique in users table
4. **Not Null**: Required fields specified with NOT NULL
5. **Default Values**: Timestamps have default current timestamp values
