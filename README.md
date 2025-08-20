# CampusConnect - Teachers Portal

A modern Spring Boot REST API service for the CampusConnect platform's teacher module, built with **Clean Hexagonal Architecture** for maximum maintainability, testability, and separation of concerns.

## 🏗️ Architecture

This application follows **Hexagonal Architecture** (Ports & Adapters) principles:

- **Domain Layer**: Pure business entities and rules (framework-independent)
- **Application Layer**: Use cases and port interfaces (business logic orchestration)  
- **Adapters Layer**: External integrations (web controllers, repositories, clients)

### Package Structure

```
com.campusconnect.teachersportal/
├── domain/                    # 🏛️ Domain Layer
│   ├── auth/                  # Authentication entities
│   ├── courses/               # Course domain models
│   ├── attendance/            # Attendance domain models
│   ├── assessments/           # Assessment domain models
│   ├── grades/                # Grade domain models
│   ├── availability/          # Availability domain models
│   └── notifications/         # Notification domain models
├── application/               # 🔄 Application Layer
│   ├── auth/ports/            # Authentication use cases & ports
│   ├── courses/ports/         # Course management ports
│   ├── attendance/ports/      # Attendance tracking ports
│   ├── assessments/ports/     # Assessment management ports
│   ├── grades/ports/          # Grade management ports
│   ├── availability/ports/    # Availability management ports
│   ├── calendar/ports/        # Calendar integration ports
│   ├── notifications/ports/   # Notification system ports
│   ├── account/ports/         # Account management ports
│   ├── canteen/ports/         # Canteen integration ports
│   ├── store/ports/           # Store integration ports
│   └── exports/ports/         # Export functionality ports
├── adapters/                  # 🔌 Adapters Layer
│   ├── in/web/                # REST API controllers
│   ├── out/persistence/mock/  # In-memory repositories
│   └── out/integration/       # External service clients
├── dto/                       # Data Transfer Objects
├── infrastructure/            # Infrastructure configuration
└── common/                    # Shared utilities
```

## ✨ Features

- **🔐 Authentication & Authorization**: JWT-based auth with role-based access (TITULAR/AYUDANTE)
- **📚 Course Management**: View assigned courses and student rosters
- **📋 Attendance Tracking**: Record and manage student attendance by date
- **📊 Grade Management**: Create, update, and publish grades (TITULAR only)
- **📅 Availability Management**: Define teaching availability by day/time/modality
- **🗓️ Calendar Integration**: View class schedules and exam dates
- **🔔 Notifications**: Real-time notifications for grade publications
- **💰 Account Integration**: View balance, canteen reservations, store orders
- **📄 CSV Export**: Export canteen and store data
- **📖 API Documentation**: Complete OpenAPI/Swagger documentation

## 🛠️ Technology Stack

- **Java 21** - Modern Java features
- **Spring Boot 3.2.0** - Latest Spring framework
- **Spring Security** - JWT authentication & authorization
- **OpenAPI 3** - API documentation with Swagger UI
- **Maven** - Build management
- **Docker** - Containerization support
- **Hexagonal Architecture** - Clean architecture principles

## 🚀 Quick Start

### Prerequisites

- Java 21+
- Maven 3.6+
- Docker (optional)

### Running the Application

1. **Clone and navigate**
   ```bash
   git clone <repository-url>
   cd CampusConnect-Profesores
   ```

2. **Run with Maven**
   ```bash
   mvn spring-boot:run
   ```

3. **Access the application**
   - **API Base**: http://localhost:8080
   - **Swagger UI**: http://localhost:8080/swagger-ui.html
   - **API Docs**: http://localhost:8080/api-docs

### Docker Deployment

```bash
docker-compose up --build
```

## 🔑 Demo Credentials

| Role | Email | Password |
|------|-------|----------|
| TITULAR | `titular@campusconnect.com` | `password123` |
| AYUDANTE | `ayudante@campusconnect.com` | `password123` |

## 📡 API Examples

### Authentication

```bash
# Login
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email": "titular@campusconnect.com", "password": "password123"}'

# Response: {"token": "eyJ...", "role": "TITULAR", "docenteId": "DOC-1"}
```

### Course Management

```bash
# Get teacher courses
curl -X GET http://localhost:8080/teachers/me/courses \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"

# Get course details
curl -X GET http://localhost:8080/teaching/courses/CUR-1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### Attendance Management

```bash
# Get attendance for date
curl -X GET http://localhost:8080/teaching/courses/CUR-1/attendance/2025-03-10 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"

# Update attendance
curl -X PUT http://localhost:8080/teaching/courses/CUR-1/attendance/2025-03-10 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"items": [{"alumnoId": "ALU-1", "estado": "P"}]}'
```

### Grade Management (TITULAR only)

```bash
# Get assessment grades
curl -X GET http://localhost:8080/teaching/assessments/ASS-1/grades \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"

# Update grades
curl -X PUT http://localhost:8080/teaching/assessments/ASS-1/grades \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '[{"alumnoId": "ALU-1", "nota": 8}]'

# Publish grades
curl -X POST http://localhost:8080/teaching/assessments/ASS-1:publish \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Idempotency-Key: unique-key-123"
```

## 🏛️ Hexagonal Architecture Benefits

### Achieved Implementation

- **Clean Separation**: Domain, Application, and Infrastructure clearly separated
- **Dependency Inversion**: Application depends only on port abstractions
- **Framework Independence**: Domain entities are pure Java records
- **High Testability**: Easy to test with mock port implementations
- **Flexibility**: Can swap implementations without changing business logic
- **Maintainability**: External changes don't affect core business logic

### Port Types

- **In-Ports**: Use cases triggered from outside (e.g., `iAuthUseCase`, `iCoursesUseCase`)
- **Out-Ports**: Dependencies needed by application (e.g., `iDocenteRepository`, `iNotificationClient`)

## 📋 Business Rules

### Role-Based Access Control
- **AYUDANTE**: Can only manage attendance
- **TITULAR**: Can manage attendance, grades, and publish grades

### Attendance Rules
- Cannot register attendance before class date
- Date must match course's scheduled weekday
- Attendance editable after class date

### Grade Rules
- Only TITULAR can update/publish grades
- Grades must be between 0-10
- Publishing is idempotent via Idempotency-Key

### Availability Rules
- PRESENCIAL requires at least one sede
- VIRTUAL cannot specify sedes
- Unique constraint: (docenteId, diaSemana, turno, modalidad)

## ⚙️ Configuration

### Profiles
- **mock** (default): In-memory data and mock external services
- **mysql**: MySQL database integration (future)

### Key Configuration
```yaml
teachers-portal:
  jwt:
    secret: your-secret-key
    expiration: 86400000 # 24 hours
  timezone: America/Argentina/Buenos_Aires
```

## 🧪 Testing

```bash
mvn test
```

**Test Coverage**:
- Authentication & authorization flows
- Business rule validation
- Error handling scenarios
- Hexagonal architecture boundaries
- CSV export functionality

## 🔮 Future Enhancements

### Database Integration
- MySQL integration ready (uncomment JPA dependencies)
- Set `SPRING_PROFILES_ACTIVE=mysql`
- Configure database in `application.yml`

### External Services
Replace mock clients with real HTTP clients:
- Backoffice service
- Notifications service  
- Canteen service
- Store service
- Accounts service

### Additional Adapters
Hexagonal architecture enables easy addition of:
- GraphQL API adapter
- Message queue adapters (RabbitMQ, Kafka)
- Different databases (MongoDB, PostgreSQL)
- Cache adapters (Redis, Hazelcast)

## 🎯 Design Patterns

- **Hexagonal Architecture**: Ports and adapters for clean boundaries
- **Repository Pattern**: Data access abstraction
- **Use Case Pattern**: Business logic organization
- **DTO Pattern**: Request/response data transfer
- **Mock Pattern**: Configurable test implementations
- **Outbox Pattern**: Event publishing with idempotency

## 📚 Documentation

- **Swagger UI**: `/swagger-ui.html`
- **API Docs**: `/api-docs`
- **Application Logs**: For debugging
- **Architecture Docs**: This README

## 📄 License

MIT License - see LICENSE file for details.

---

**Built with ❤️ using Clean Hexagonal Architecture**
