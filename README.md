 # Modern HR & Payroll Management System

A comprehensive HR and Payroll Management System built with modern technologies, featuring role-based access control, automated payroll processing, and integrated microservices.

## 🏗️ Architecture Overview

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   React Frontend│    │ Spring Boot API │    │ Node.js Service │
│   (Port 3000)   │◄──►│   (Port 8080)   │◄──►│   (Port 3001)   │
└─────────────────┘    └─────────────────┘    └─────────────────┘
                                │                       │
                                ▼                       ▼
                       ┌─────────────────┐    ┌─────────────────┐
                       │   PostgreSQL    │    │   PostgreSQL    │
                       │   (Port 5432)   │    │   (Port 5432)   │
                       └─────────────────┘    └─────────────────┘
```

## 🚀 Tech Stack

### Frontend
- **React 18** - Latest version with functional components and hooks
- **React Router** - Client-side routing
- **Axios** - HTTP client for API requests
- **TailwindCSS** - Utility-first CSS framework
- **React Hook Form** - Form handling and validation

### Backend (Core API)
- **Spring Boot 3.x** - Latest version with Spring Security
- **Spring Data JPA** - Object-relational mapping
- **Spring Security** - JWT-based authentication
- **PostgreSQL** - Primary database
- **Hibernate Validator** - Bean validation
- **Swagger/OpenAPI** - API documentation

### Backend (Support Microservice)
- **Node.js** - Runtime environment
- **Express.js** - Web framework
- **Nodemailer** - Email notifications
- **PDFKit** - PDF generation
- **JWT** - Authentication tokens

### DevOps
- **Docker** - Containerization
- **Docker Compose** - Multi-container orchestration
- **Environment Variables** - Configuration management

## 📁 Project Structure

```
human_resourse/
├── frontend/                 # React application
│   ├── public/
│   ├── src/
│   │   ├── components/      # Reusable UI components
│   │   ├── pages/          # Page components
│   │   ├── services/       # API services
│   │   ├── hooks/          # Custom React hooks
│   │   ├── utils/          # Utility functions
│   │   └── styles/         # CSS styles
│   ├── package.json
│   └── Dockerfile
├── backend/                 # Spring Boot application
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/hr/
│   │   │   │       ├── controller/    # REST controllers
│   │   │   │       ├── service/       # Business logic
│   │   │   │       ├── repository/    # Data access layer
│   │   │   │       ├── entity/        # JPA entities
│   │   │   │       ├── dto/           # Data transfer objects
│   │   │   │       ├── config/        # Configuration classes
│   │   │   │       ├── security/      # Security configuration
│   │   │   │       └── exception/     # Exception handlers
│   │   │   └── resources/
│   │   │       ├── application.yml
│   │   │       └── data.sql
│   │   └── test/           # Unit tests
│   ├── pom.xml
│   └── Dockerfile
├── microservice/           # Node.js microservice
│   ├── src/
│   │   ├── controllers/    # Route handlers
│   │   ├── services/       # Business logic
│   │   ├── middleware/     # Custom middleware
│   │   ├── utils/          # Utility functions
│   │   └── config/         # Configuration
│   ├── package.json
│   └── Dockerfile
├── database/              # Database scripts
│   ├── init.sql
│   └── seed.sql
├── docker-compose.yml     # Multi-container setup
├── .env.example          # Environment variables template
└── postman/              # API documentation
    └── HR_System.postman_collection.json
```

## 🛠️ Setup Instructions

### Prerequisites
- Docker and Docker Compose
- Node.js 18+ (for local development)
- Java 17+ (for local development)
- Maven (for local development)

### Quick Start with Docker

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd human_resourse
   ```

2. **Set up environment variables**
   ```bash
   cp .env.example .env
   # Edit .env file with your configuration
   ```

3. **Start all services**
   ```bash
   docker-compose up -d
   ```

4. **Access the application**
   - Frontend: http://localhost:3000
   - Spring Boot API: http://localhost:8080
   - Node.js Microservice: http://localhost:3001
   - Swagger Documentation: http://localhost:8080/swagger-ui.html
   - PostgreSQL: localhost:5432

### Local Development Setup

#### Frontend
```bash
cd frontend
npm install
npm start
```

#### Backend (Spring Boot)
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

#### Microservice (Node.js)
```bash
cd microservice
npm install
npm run dev
```

## 👥 User Roles & Access

### Admin
- Full system access
- Employee management
- Payroll processing
- System configuration
- Reports generation

### HR Manager
- Employee management
- Leave approval
- Payroll processing
- Reports access

### Employee
- Personal dashboard
- Leave application
- Payslip download
- Profile management

## 🔐 Default Users

| Role | Email | Password |
|------|-------|----------|
| Admin | admin@hr.com | admin123 |
| HR Manager | hr@hr.com | hr123 |
| Employee | employee@hr.com | employee123 |

## 📊 Features

### Core Features
- ✅ User authentication with JWT
- ✅ Role-based access control
- ✅ Employee management (CRUD)
- ✅ Payroll processing with tax calculations
- ✅ Leave management system
- ✅ Attendance tracking
- ✅ PDF generation (payslips, reports)
- ✅ Email notifications
- ✅ Dashboard with analytics

### Technical Features
- ✅ RESTful API design
- ✅ Comprehensive API documentation
- ✅ Unit testing
- ✅ Docker containerization
- ✅ Environment-based configuration
- ✅ Database migrations
- ✅ Error handling and validation

## 🧪 Testing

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

## 📚 API Documentation

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **Postman Collection**: `postman/HR_System.postman_collection.json`

## 🔧 Configuration

### Environment Variables
- `DB_HOST`: PostgreSQL host
- `DB_PORT`: PostgreSQL port
- `DB_NAME`: Database name
- `DB_USER`: Database username
- `DB_PASSWORD`: Database password
- `JWT_SECRET`: JWT signing secret
- `SMTP_HOST`: Email server host
- `SMTP_PORT`: Email server port
- `SMTP_USER`: Email username
- `SMTP_PASS`: Email password

## 🚀 Deployment

### Production Deployment
1. Update environment variables for production
2. Build Docker images: `docker-compose build`
3. Deploy: `docker-compose -f docker-compose.prod.yml up -d`

### Scaling
- Frontend: Scale horizontally behind a load balancer
- Backend: Scale Spring Boot instances
- Database: Use PostgreSQL clustering
- Microservice: Scale Node.js instances

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License.

## 🆘 Support

For support and questions:
- Create an issue in the repository
- Contact the development team
- Check the documentation

---

**Happy Coding! 🎉**