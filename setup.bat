 @echo off
setlocal enabledelayedexpansion

echo.
echo ========================================
echo    HR ^& Payroll Management System Setup
echo ========================================
echo.

REM Check if Docker is installed
echo [INFO] Checking Docker installation...
docker --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Docker is not installed. Please install Docker Desktop first.
    pause
    exit /b 1
)

docker-compose --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Docker Compose is not installed. Please install Docker Compose first.
    pause
    exit /b 1
)

echo [SUCCESS] Docker and Docker Compose are installed

REM Create environment file
echo [INFO] Setting up environment variables...
if not exist .env (
    copy env.example .env
    echo [SUCCESS] Created .env file from template
) else (
    echo [WARNING] .env file already exists, skipping...
)

REM Stop any existing containers
echo [INFO] Stopping any existing containers...
docker-compose down --remove-orphans

REM Build images
echo [INFO] Building Docker images...
docker-compose build --no-cache

REM Start services
echo [INFO] Starting services...
docker-compose up -d

echo [SUCCESS] Services started successfully

REM Wait for services to be ready
echo [INFO] Waiting for services to be ready...

REM Wait for PostgreSQL
echo [INFO] Waiting for PostgreSQL...
:wait_postgres
docker-compose exec -T postgres pg_isready -U hr_user -d hr_system >nul 2>&1
if %errorlevel% neq 0 (
    timeout /t 2 /nobreak >nul
    goto wait_postgres
)
echo [SUCCESS] PostgreSQL is ready

REM Wait for Spring Boot backend
echo [INFO] Waiting for Spring Boot backend...
:wait_backend
curl -f http://localhost:8080/actuator/health >nul 2>&1
if %errorlevel% neq 0 (
    timeout /t 5 /nobreak >nul
    goto wait_backend
)
echo [SUCCESS] Spring Boot backend is ready

REM Wait for Node.js microservice
echo [INFO] Waiting for Node.js microservice...
:wait_microservice
curl -f http://localhost:3001/health >nul 2>&1
if %errorlevel% neq 0 (
    timeout /t 5 /nobreak >nul
    goto wait_microservice
)
echo [SUCCESS] Node.js microservice is ready

REM Wait for React frontend
echo [INFO] Waiting for React frontend...
:wait_frontend
curl -f http://localhost:3000 >nul 2>&1
if %errorlevel% neq 0 (
    timeout /t 5 /nobreak >nul
    goto wait_frontend
)
echo [SUCCESS] React frontend is ready

REM Display system information
echo.
echo [SUCCESS] 🎉 HR System is now running!
echo.
echo 📋 System Information:
echo ========================================
echo 🌐 Frontend (React):     http://localhost:3000
echo 🔧 Backend (Spring):     http://localhost:8080
echo 📧 Microservice (Node):  http://localhost:3001
echo 🗄️  Database (PostgreSQL): localhost:5432
echo 📚 API Documentation:    http://localhost:8080/swagger-ui.html
echo.
echo 👥 Default Users:
echo ========================================
echo 🔑 Admin:     admin@hr.com / admin123
echo 👤 HR:        hr@hr.com / hr123
echo 👷 Employee:  employee@hr.com / employee123
echo.
echo 📁 Project Structure:
echo ========================================
echo 📂 frontend/     - React application
echo 📂 backend/      - Spring Boot API
echo 📂 microservice/ - Node.js microservice
echo 📂 database/     - Database scripts
echo 📂 postman/      - API collection
echo.
echo 🛠️  Useful Commands:
echo ========================================
echo 📊 View logs:           docker-compose logs -f
echo 🛑 Stop services:       docker-compose down
echo 🔄 Restart services:    docker-compose restart
echo 🧹 Clean up:           docker-compose down -v --remove-orphans
echo.
echo 📖 Next Steps:
echo ========================================
echo 1. Open http://localhost:3000 in your browser
echo 2. Login with one of the default users
echo 3. Explore the different modules
echo 4. Import the Postman collection for API testing
echo 5. Check the README.md for detailed documentation
echo.

pause