# FitAI Project - Copilot Instructions

## Project Overview
FitAI is a full-stack AI-powered fitness assistant application with:
- **Frontend:** React.js
- **Backend:** Java Spring Boot with Maven
- **Database:** MySQL
- **Architecture:** REST API with Spring Data JPA/Hibernate

## Development Setup Instructions

### Prerequisites
- Node.js 14+ and npm
- Java JDK 11 or higher
- Maven 3.6+
- MySQL 8.0+
- Git

### Frontend Development
```bash
cd frontend
npm install
npm start
```

### Backend Development
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

## Project Structure
- `frontend/` - React.js application
- `backend/` - Spring Boot REST API
- `docs/` - Project documentation

## Coding Standards

### Frontend (React)
- Use functional components with hooks
- Implement proper error handling
- Follow React best practices
- Use axios for HTTP requests
- Organize components by feature

### Backend (Spring Boot)
- Follow Spring Boot conventions
- Use Spring Data JPA for data access
- Implement proper exception handling
- Use DTOs for API responses
- Organize code by domain/module:
  - `controller/` - REST endpoints
  - `service/` - Business logic
  - `repository/` - Database access
  - `model/` - Entity classes
  - `config/` - Configuration classes
  - `util/` - Utility classes

### Database (MySQL)
- Use proper naming conventions
- Implement referential integrity
- Create appropriate indexes
- Document schema changes

## API Conventions
- Use RESTful principles
- Version APIs (e.g., /api/v1/...)
- Return JSON responses
- Use proper HTTP status codes
- Document all endpoints in Postman

## Git Workflow
- Create feature branches: `feature/module-name`
- Bug fixes: `bugfix/issue-description`
- Create pull requests for code review
- Merge to main only after approval

## Key Modules to Develop
1. User Management (Registration, Login, Profile)
2. Fitness Tracking (Activity logging)
3. Health Metrics (BMI, Calories, Water intake, Sleep)
4. Goal Management
5. AI Chatbot Assistant

## Testing Requirements
- Backend: JUnit tests for services
- Frontend: React Testing Library tests
- API: Postman test collections
- Integration: TestContainers for database tests

## Documentation
Keep the following updated:
- README.md - Project overview
- API_DOCUMENTATION.md - API endpoints
- DATABASE_SCHEMA.md - Database structure
- SETUP_GUIDE.md - Setup instructions

## Common Development Tasks

### Adding a New Feature
1. Create feature branch
2. Develop feature in backend/frontend
3. Write tests
4. Update documentation
5. Create pull request

### Running Tests
```bash
# Backend
cd backend
mvn test

# Frontend
cd frontend
npm test
```

### Building for Production
```bash
# Backend
cd backend
mvn clean package

# Frontend
cd frontend
npm run build
```

## Useful Commands

### Maven Commands
- `mvn clean install` - Clean build
- `mvn spring-boot:run` - Run Spring Boot app
- `mvn test` - Run tests
- `mvn package` - Create JAR

### npm Commands
- `npm install` - Install dependencies
- `npm start` - Start dev server
- `npm test` - Run tests
- `npm run build` - Production build

## Support & Resources
- Spring Boot Documentation: https://spring.io/projects/spring-boot
- React Documentation: https://react.dev
- MySQL Documentation: https://dev.mysql.com/doc
- Maven Documentation: https://maven.apache.org/guides
