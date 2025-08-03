 # 🚀 Quick Start Guide

Get the HR & Payroll Management System up and running in minutes!

## Prerequisites

- **Docker Desktop** (with Docker Compose)
- **Git** (to clone the repository)
- **4GB+ RAM** available for Docker containers

## 🎯 One-Click Setup

### Windows Users
```bash
# Double-click the setup.bat file or run:
setup.bat
```

### Linux/Mac Users
```bash
# Make the script executable and run:
chmod +x setup.sh
./setup.sh
```

## 🔧 Manual Setup (Alternative)

If the one-click setup doesn't work, follow these steps:

### 1. Clone the Repository
```bash
git clone <repository-url>
cd human_resourse
```

### 2. Set Up Environment
```bash
# Copy environment template
cp env.example .env

# Edit .env file with your configuration (optional)
# The default values should work for local development
```

### 3. Start Services
```bash
# Build and start all services
docker-compose up -d --build

# Wait for services to be ready (about 2-3 minutes)
```

### 4. Verify Installation
```bash
# Check if all services are running
docker-compose ps

# View logs if needed
docker-compose logs -f
```

## 🌐 Access the System

Once setup is complete, you can access:

| Service | URL | Description |
|---------|-----|-------------|
| **Frontend** | http://localhost:3000 | React application |
| **Backend API** | http://localhost:8080 | Spring Boot REST API |
| **API Docs** | http://localhost:8080/swagger-ui.html | Swagger documentation |
| **Microservice** | http://localhost:3001 | Node.js microservice |
| **Database** | localhost:5432 | PostgreSQL database |

## 👥 Default Users

| Role | Email | Password | Access Level |
|------|-------|----------|--------------|
| **Admin** | admin@hr.com | admin123 | Full system access |
| **HR Manager** | hr@hr.com | hr123 | HR operations |
| **Employee** | employee@hr.com | employee123 | Employee portal |

## 🧪 Test the System

### 1. Login Test
1. Open http://localhost:3000
2. Login with any default user
3. Verify you can access the dashboard

### 2. API Test
1. Open http://localhost:8080/swagger-ui.html
2. Try the `/api/auth/login` endpoint
3. Use the credentials from the default users

### 3. Postman Collection
1. Import `postman/HR_System.postman_collection.json`
2. Set the `baseUrl` variable to `http://localhost:8080`
3. Run the login request to get a token
4. Test other endpoints

## 🛠️ Common Issues & Solutions

### Port Already in Use
```bash
# Check what's using the ports
netstat -ano | findstr :3000
netstat -ano | findstr :8080
netstat -ano | findstr :3001
netstat -ano | findstr :5432

# Stop the conflicting service or change ports in .env
```

### Docker Issues
```bash
# Restart Docker Desktop
# Clear Docker cache
docker system prune -a

# Rebuild containers
docker-compose down -v
docker-compose up -d --build
```

### Database Connection Issues
```bash
# Check if PostgreSQL is running
docker-compose logs postgres

# Restart the database
docker-compose restart postgres
```

### Frontend Not Loading
```bash
# Check frontend logs
docker-compose logs frontend

# Rebuild frontend
docker-compose build frontend
docker-compose up -d frontend
```

## 📊 System Monitoring

### View Logs
```bash
# All services
docker-compose logs -f

# Specific service
docker-compose logs -f backend
docker-compose logs -f frontend
docker-compose logs -f microservice
```

### Check Service Status
```bash
# Service status
docker-compose ps

# Resource usage
docker stats
```

### Health Checks
```bash
# Backend health
curl http://localhost:8080/actuator/health

# Microservice health
curl http://localhost:3001/health

# Frontend
curl http://localhost:3000
```

## 🧹 Cleanup

### Stop Services
```bash
docker-compose down
```

### Remove Everything (Including Data)
```bash
docker-compose down -v --remove-orphans
docker system prune -a
```

## 📚 Next Steps

1. **Explore the Features**
   - Employee management
   - Payroll processing
   - Leave management
   - Reports generation

2. **Customize the System**
   - Modify the database schema
   - Add new features
   - Customize the UI

3. **Deploy to Production**
   - Set up production environment variables
   - Configure SSL certificates
   - Set up monitoring and logging

4. **Extend the System**
   - Add new microservices
   - Integrate with external systems
   - Implement additional features

## 🆘 Need Help?

- Check the main [README.md](README.md) for detailed documentation
- Review the API documentation at http://localhost:8080/swagger-ui.html
- Import the Postman collection for API testing
- Check the logs for error messages

---

**Happy HR Management! 🎉**