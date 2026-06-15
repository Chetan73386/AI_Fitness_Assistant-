# Setup Guide

## Prerequisites

Before starting, ensure you have installed:

1. **Node.js** (v14 or higher)
   - Download: https://nodejs.org/
   - Verify: `node --version` and `npm --version`

2. **Java JDK 11 or higher**
   - Download: https://www.oracle.com/java/technologies/downloads/
   - Verify: `java -version`

3. **Maven** (v3.6 or higher)
   - Download: https://maven.apache.org/download.cgi
   - Verify: `mvn --version`

4. **MySQL Server** (v8.0 or higher)
   - Download: https://www.mysql.com/downloads/mysql/
   - Verify: `mysql --version`

5. **Git**
   - Download: https://git-scm.com/
   - Verify: `git --version`

---

## Setup Instructions

### 1. Clone or Download Project

```bash
git clone <repository-url>
cd MCA_Project
```

### 2. Database Setup

#### Option A: Using MySQL CLI

1. Start MySQL server
2. Open MySQL command line or MySQL Workbench
3. Run the database creation script:

```sql
CREATE DATABASE IF NOT EXISTS fitai_db;
USE fitai_db;

-- Run all tables creation SQL from DATABASE_SCHEMA.md
```

#### Option B: Using Spring Boot Auto-Creation

The database tables will be automatically created when Spring Boot starts (configured with `ddl-auto: update`).

Just make sure the database exists:

```sql
CREATE DATABASE IF NOT EXISTS fitai_db;
```

### 3. Backend Setup

#### Step 1: Navigate to Backend Directory

```bash
cd backend
```

#### Step 2: Update Configuration (if needed)

Edit `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/fitai_db?useSSL=false&serverTimezone=UTC
    username: root           # Change if different
    password: root           # Change if different
```

#### Step 3: Build the Project

```bash
mvn clean install
```

This will:
- Download dependencies
- Compile the Java code
- Run tests
- Create JAR file

#### Step 4: Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file:

```bash
java -jar target/fitai-backend-1.0.0.jar
```

The backend will start on: `http://localhost:8080/api/v1`

**Expected Output:**
```
Started FitaiApplication in X.XXX seconds
```

### 4. Frontend Setup

#### Step 1: Navigate to Frontend Directory

From the project root:

```bash
cd frontend
```

#### Step 2: Install Dependencies

```bash
npm install
```

This will install all required npm packages listed in `package.json`.

#### Step 3: Start Development Server

```bash
npm start
```

The frontend will automatically open at: `http://localhost:3000`

**Expected Output:**
```
webpack compiled successfully
Compiled successfully!
```

---

## Verify Installation

### Check Backend
```bash
curl http://localhost:8080/api/v1/users/1
```

### Check Frontend
Open browser and navigate to `http://localhost:3000`

You should see the FitAI dashboard.

---

## Project Structure After Setup

```
MCA_Project/
├── frontend/
│   ├── node_modules/          # Installed npm packages
│   ├── public/                # Static files
│   ├── src/                   # React source code
│   ├── package.json
│   └── ...
├── backend/
│   ├── target/                # Compiled Java classes and JAR
│   ├── src/                   # Java source code
│   ├── pom.xml
│   └── ...
├── docs/                      # Documentation
├── README.md
└── ...
```

---

## Common Issues and Solutions

### Issue: Port 8080 Already in Use (Backend)

**Solution:**
```bash
# Find process using port 8080
lsof -i :8080  # Mac/Linux

# Kill the process
kill -9 <PID>

# Or change port in application.yml
server:
  port: 8081
```

### Issue: Port 3000 Already in Use (Frontend)

**Solution:**
```bash
# Find process using port 3000
lsof -i :3000  # Mac/Linux

# Kill the process
kill -9 <PID>

# Or let npm use a different port
PORT=3001 npm start
```

### Issue: MySQL Connection Error

**Solution:**
1. Verify MySQL is running: `mysql -u root -p`
2. Check database exists: `SHOW DATABASES;`
3. Verify credentials in `application.yml`
4. Ensure port 3306 is not blocked

### Issue: Java Version Mismatch

**Solution:**
```bash
# Check Java version
java -version

# Should show Java 11 or higher
# If not, update JAVA_HOME environment variable
```

### Issue: npm Dependencies Installation Fails

**Solution:**
```bash
# Clear npm cache
npm cache clean --force

# Remove node_modules and reinstall
rm -rf node_modules
npm install
```

### Issue: Maven Build Fails

**Solution:**
```bash
# Clean and reinstall
mvn clean install -U

# Skip tests if needed
mvn clean install -DskipTests
```

---

## Development Workflow

### 1. Start MySQL (if not running)

```bash
# Mac (Homebrew)
brew services start mysql

# Windows (Command Prompt - Run as Admin)
net start MySQL80

# Linux (systemd)
sudo systemctl start mysql
```

### 2. Start Backend

```bash
cd backend
mvn spring-boot:run
```

### 3. Start Frontend (in new terminal)

```bash
cd frontend
npm start
```

### 4. Access Application

Open browser: `http://localhost:3000`

---

## Testing

### Run Backend Tests

```bash
cd backend
mvn test
```

### Run Frontend Tests

```bash
cd frontend
npm test
```

---

## Building for Production

### Build Backend

```bash
cd backend
mvn clean package
```

Creates JAR: `target/fitai-backend-1.0.0.jar`

### Build Frontend

```bash
cd frontend
npm run build
```

Creates optimized build: `build/` directory

---

## Database Seeding (Optional)

To add sample data:

```sql
USE fitai_db;

-- Insert sample user
INSERT INTO users (name, email, password, age, gender, height, weight) 
VALUES ('John Doe', 'john@example.com', 'password123', 25, 'M', 175, 70);

-- Insert sample activity
INSERT INTO fitness_activities (user_id, activity_type, duration, distance, calories_burned) 
VALUES (1, 'Running', 30, 5.5, 350);

-- Insert sample goal
INSERT INTO goals (user_id, goal_type, target_value, deadline, status) 
VALUES (1, 'Weight Loss', '65 kg', '2026-12-31', 'ACTIVE');
```

---

## Environment Variables

### Backend (application.yml)
- `DATABASE_URL`: MySQL connection URL
- `DATABASE_USERNAME`: MySQL username
- `DATABASE_PASSWORD`: MySQL password
- `SERVER_PORT`: Backend server port

### Frontend (.env)
- `REACT_APP_API_URL`: Backend API URL (default: http://localhost:8080/api/v1)

---

## API Documentation

Once backend is running, access:
- Swagger UI: `http://localhost:8080/swagger-ui.html` (if added)
- API Base: `http://localhost:8080/api/v1`
- See [API_DOCUMENTATION.md](API_DOCUMENTATION.md) for endpoints

---

## Troubleshooting Commands

```bash
# Check if ports are in use
netstat -tlnp  # Linux/Mac
netstat -ano   # Windows

# Verify Java installation
java -version
javac -version

# Verify Maven installation
mvn --version

# Verify Node.js installation
node --version
npm --version

# Verify MySQL is running
mysql -u root -p -e "SELECT 1"
```

---

## Support

For issues or questions:
1. Check this setup guide
2. Review README.md files in each directory
3. Check logs in console output
4. Review backend/target/logs (if logging is configured)

---

## Next Steps

1. Complete the setup using this guide
2. Access the frontend at `http://localhost:3000`
3. Create a user account by registering
4. Test features:
   - Log fitness activities
   - Track health metrics
   - Set and manage goals
   - Chat with AI assistant
