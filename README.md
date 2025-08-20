# CampusConnect Teachers Portal

A comprehensive Spring Boot REST API service for the CampusConnect platform's teacher module (Módulo Docentes). This service provides complete functionality for teachers to manage courses, attendance, grades, availability, and more.

## Features

- **Authentication & Authorization**: JWT-based authentication with role-based access control (TITULAR/AYUDANTE)
- **Course Management**: View assigned courses and student rosters
- **Attendance Management**: Record and manage student attendance by date
- **Grade Management**: Create, update, and publish student grades (TITULAR only)
- **Availability Management**: Define teaching availability by day, time, and modality
- **Calendar Integration**: View class schedules and exam dates
- **Notifications**: Real-time notifications for grade publications
- **Account Management**: View account balance, canteen reservations, and store orders
- **CSV Export**: Export canteen and store data to CSV format
- **OpenAPI Documentation**: Complete Swagger UI documentation

## Technology Stack

- **Java 21**
- **Spring Boot 3.2.0**
- **Spring Security** with JWT authentication
- **OpenAPI 3** with Swagger UI
- **Maven** for build management
- **Docker** for containerization
- **MySQL** for future database integration (currently using in-memory mock data)

## Quick Start

### Prerequisites

- Java 21 or higher
- Maven 3.6+
- Docker (optional)

### Running Locally

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd teachers-portal
   ```

2. **Run with Maven**
   ```bash
   mvn spring-boot:run
   ```

3. **Access the application**
   - API Base URL: `http://localhost:8080`
   - Swagger UI: `http://localhost:8080/swagger-ui.html`
   - API Docs: `http://localhost:8080/api-docs`

### Running with Docker

1. **Build and run with Docker Compose**
   ```bash
   docker-compose up --build
   ```

2. **Access the application**
   - Same URLs as above
   - MySQL will be available on port 3306

## API Documentation

### Authentication

#### Login
```bash
# Login as TITULAR teacher
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "titular@campusconnect.com",
    "password": "password123"
  }'

# Response:
# {
#   "token": "eyJhbGciOiJIUzUxMiJ9...",
#   "role": "TITULAR",
#   "docenteId": "DOC-1"
# }

# Login as AYUDANTE teacher
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "ayudante@campusconnect.com",
    "password": "password123"
  }'
```

#### Logout
```bash
curl -X POST http://localhost:8080/auth/logout \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### Course Management

#### Get Teacher Courses
```bash
# Get all courses for the authenticated teacher
curl -X GET http://localhost:8080/teachers/me/courses \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"

# Get courses for specific period
curl -X GET "http://localhost:8080/teachers/me/courses?period=2025Q2" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

#### Get Course Details
```bash
curl -X GET http://localhost:8080/teaching/courses/CUR-1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

#### Get Course Roster
```bash
curl -X GET http://localhost:8080/teaching/courses/CUR-1/roster \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### Attendance Management

#### Get Attendance by Date
```bash
curl -X GET http://localhost:8080/teaching/courses/CUR-1/attendance/2025-03-10 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

#### Update Attendance
```bash
curl -X PUT http://localhost:8080/teaching/courses/CUR-1/attendance/2025-03-10 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "items": [
      {"alumnoId": "ALU-1", "estado": "P"},
      {"alumnoId": "ALU-2", "estado": "A"},
      {"alumnoId": "ALU-3", "estado": "P"}
    ]
  }'
```

#### Get Attendance Summary
```bash
curl -X GET "http://localhost:8080/teaching/courses/CUR-1/attendance?from=2025-03-01&to=2025-03-31" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### Grade Management (TITULAR only)

#### Get Course Assessments
```bash
curl -X GET http://localhost:8080/teaching/courses/CUR-1/assessments \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

#### Get Assessment Grades
```bash
curl -X GET http://localhost:8080/teaching/assessments/ASS-1/grades \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

#### Update Grades
```bash
curl -X PUT http://localhost:8080/teaching/assessments/ASS-1/grades \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '[
    {"alumnoId": "ALU-1", "nota": 8},
    {"alumnoId": "ALU-2", "nota": 7},
    {"alumnoId": "ALU-3", "nota": 9}
  ]'
```

#### Publish Grades
```bash
curl -X POST http://localhost:8080/teaching/assessments/ASS-1:publish \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Idempotency-Key: unique-key-123"
```

### Availability Management

#### Get Teacher Availability
```bash
curl -X GET http://localhost:8080/teachers/me/availability \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

#### Update Availability
```bash
curl -X PUT http://localhost:8080/teachers/me/availability \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '[
    {
      "diaSemana": 1,
      "turno": "NOCHE",
      "modalidad": "VIRTUAL",
      "sedes": [],
      "materias": []
    },
    {
      "diaSemana": 2,
      "turno": "MANANA",
      "modalidad": "PRESENCIAL",
      "sedes": ["Montserrat", "Belgrano"],
      "materias": []
    }
  ]'
```

#### Get Sedes Catalog
```bash
curl -X GET http://localhost:8080/catalog/sedes
```

### Calendar & Notifications

#### Get Teacher Calendar
```bash
curl -X GET "http://localhost:8080/teachers/me/calendar?from=2025-03-01&to=2025-03-31" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

#### Get Notifications
```bash
curl -X GET http://localhost:8080/teachers/me/notifications \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

#### Mark Notification as Read
```bash
curl -X POST http://localhost:8080/teachers/me/notifications/NOTIF-123:read \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### Account, Canteen & Store

#### Get Account Balance
```bash
curl -X GET http://localhost:8080/teachers/me/account/balance \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

#### Get Canteen Reservations
```bash
curl -X GET "http://localhost:8080/teachers/me/canteen/reservations?from=2025-03-01&to=2025-03-31&page=0&size=20" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

#### Export Canteen Reservations to CSV
```bash
curl -X GET "http://localhost:8080/teachers/me/canteen/reservations:export?from=2025-03-01&to=2025-03-31&format=csv" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Accept: text/csv" \
  --output canteen-reservations.csv
```

#### Get Store Orders
```bash
curl -X GET "http://localhost:8080/teachers/me/store/orders?from=2025-03-01&to=2025-03-31&page=0&size=20" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

#### Export Store Orders to CSV
```bash
curl -X GET "http://localhost:8080/teachers/me/store/orders:export?from=2025-03-01&to=2025-03-31&format=csv" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Accept: text/csv" \
  --output store-orders.csv
```

## Configuration

### Profiles

- **mock** (default): Uses in-memory data and mock external services
- **mysql**: Configured for MySQL database (requires setup)

### Environment Variables

- `SPRING_PROFILES_ACTIVE`: Set to `mock` or `mysql`
- `JWT_SECRET`: JWT signing secret (production only)

### Application Properties

Key configuration options in `application.yml`:

```yaml
teachers-portal:
  jwt:
    secret: your-secret-key
    expiration: 86400000 # 24 hours
  timezone: America/Argentina/Buenos_Aires
```

## Demo Data

The application includes seed data for testing:

### Teachers
- **DOC-1** (TITULAR): `titular@campusconnect.com` / `password123`
- **DOC-2** (AYUDANTE): `ayudante@campusconnect.com` / `password123`

### Courses
- **CUR-1**: Algoritmos (PRESENCIAL, Monday nights, Montserrat B-204)
- **CUR-2**: Programación (VIRTUAL, Tuesday mornings)

### Students
- Multiple students enrolled in each course (ALU-1 through ALU-15)

## Business Rules

### Role-Based Access Control
- **AYUDANTE**: Can only manage attendance
- **TITULAR**: Can manage attendance, grades, and publish grades

### Attendance Rules
- Cannot register attendance before the class date
- Date must match the course's scheduled weekday
- Attendance is editable indefinitely after the class date

### Grade Rules
- Only TITULAR teachers can update and publish grades
- Grades must be between 0 and 10
- Grade publishing is idempotent using Idempotency-Key header

### Availability Rules
- PRESENCIAL availability requires at least one sede
- VIRTUAL availability cannot specify sedes
- Unique constraint: (docenteId, diaSemana, turno, modalidad)

## Testing

Run unit tests:
```bash
mvn test
```

Key test scenarios covered:
- Authentication and authorization
- Business rule validation
- Error handling
- CSV export functionality

## Future Enhancements

### MySQL Integration
The application is prepared for MySQL integration:

1. Uncomment JPA dependencies in `pom.xml`
2. Set `SPRING_PROFILES_ACTIVE=mysql`
3. Configure database connection in `application.yml`
4. Run with `docker-compose up` to include MySQL

### External Service Integration
Replace mock clients with real HTTP clients for:
- Backoffice service
- Notifications service
- Canteen service
- Store service
- Accounts service

## Architecture

### Package Structure
```
com.campusconnect.teachersportal/
├── auth/                 # Authentication & JWT
├── courses/              # Course management
├── attendance/           # Attendance tracking
├── assessments/          # Assessment management
├── grades/              # Grade management
├── availability/        # Teacher availability
├── calendar/            # Calendar events
├── notifications/       # Notification system
├── canteen/             # Canteen integration
├── store/               # Store integration
├── account/             # Account management
├── exports/             # CSV export utilities
├── integration/         # External service clients
└── common/              # Shared utilities
```

### Key Design Patterns
- **Repository Pattern**: In-memory repositories for mock data
- **Service Layer**: Business logic separation
- **DTO Pattern**: Request/response data transfer objects
- **Mock Pattern**: Configurable mock implementations
- **Outbox Pattern**: Event publishing with idempotency

## Support

For questions or issues, please refer to:
- Swagger UI documentation at `/swagger-ui.html`
- API documentation at `/api-docs`
- Application logs for debugging

## License

MIT License - see LICENSE file for details.
