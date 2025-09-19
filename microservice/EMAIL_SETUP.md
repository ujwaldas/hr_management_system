# 📧 Email Microservice Setup Guide

## 🎯 Overview
This microservice handles all email communications for the HR Management System, including welcome emails for new employees, notifications, and general email functionality.

## 🚀 Quick Start

### 1. Install Dependencies
```bash
cd microservice
npm install
```

### 2. Environment Configuration
Copy the environment template and configure your email settings:
```bash
cp env.example .env
```

Edit `.env` file with your email credentials:
```env
# Email Service Configuration
EMAIL_SERVICE=gmail
EMAIL_USER=your-email@gmail.com
EMAIL_PASSWORD=your-app-password

# Server Configuration
PORT=3001
NODE_ENV=development

# Frontend URL for CORS
FRONTEND_URL=http://localhost:3000
```

### 3. Gmail App Password Setup
For Gmail, you need to create an App Password:

1. Go to [Google Account Settings](https://myaccount.google.com/)
2. Navigate to Security → 2-Step Verification
3. Generate App Password for "Mail"
4. Use this password in your `.env` file

### 4. Start the Service
```bash
# Development mode with auto-reload
npm run dev

# Production mode
npm start
```

## 🔧 API Endpoints

### Welcome Employee Email
```http
POST /api/email/welcome-employee
Content-Type: application/json

{
  "employeeEmail": "employee@company.com",
  "employeeName": "John Doe",
  "employeeId": "EMP001",
  "department": "Engineering",
  "position": "Software Developer",
  "managerName": "Jane Smith",
  "companyName": "TechCorp Inc."
}
```

### General Email
```http
POST /api/email/send
Content-Type: application/json

{
  "to": "recipient@example.com",
  "subject": "Email Subject",
  "htmlContent": "<h1>HTML Content</h1>",
  "textContent": "Plain text content"
}
```

### Health Check
```http
GET /api/email/health
```

## 🧪 Testing

### Run Test Script
```bash
node test-email.js
```

### Manual Testing with cURL
```bash
# Test welcome email
curl -X POST http://localhost:3001/api/email/welcome-employee \
  -H "Content-Type: application/json" \
  -d '{
    "employeeEmail": "test@example.com",
    "employeeName": "Test User",
    "employeeId": "EMP001",
    "department": "Testing",
    "position": "Tester"
  }'

# Test health check
curl http://localhost:3001/api/email/health
```

## 🔗 Integration with Backend

The Spring Boot backend automatically calls this microservice when creating new employees. Ensure the backend configuration includes:

```yaml
# application.yml
microservice:
  email:
    url: http://localhost:3001
```

## 🐳 Docker Deployment

### Build and Run
```bash
# Build image
docker build -t hr-email-microservice .

# Run container
docker run -p 3001:3001 \
  -e EMAIL_SERVICE=gmail \
  -e EMAIL_USER=your-email@gmail.com \
  -e EMAIL_PASSWORD=your-app-password \
  hr-email-microservice
```

### Docker Compose
The service is already configured in the main `docker-compose.yml` file.

## 📊 Monitoring & Logs

### Health Check
- Endpoint: `GET /api/email/health`
- Returns service status and available features

### Logs
- All email operations are logged to console
- Includes success/failure status and message IDs
- Error details for debugging

## 🛡️ Security Features

- **CORS Protection**: Configured for frontend origin
- **Helmet**: Security headers
- **Input Validation**: Required field validation
- **Error Handling**: Graceful error responses
- **JWT Authentication**: Protected endpoints (via middleware)

## 🔄 Email Templates

### Welcome Email Template
- Professional HTML design
- Employee details table
- Next steps guidance
- Company branding
- Plain text fallback

### Customization
Modify the HTML template in `src/routes/email.js` to match your company's branding and requirements.

## 🚨 Troubleshooting

### Common Issues

1. **Authentication Failed**
   - Verify email credentials
   - Check if 2FA is enabled (use App Password)
   - Ensure email service is correct

2. **CORS Errors**
   - Verify `FRONTEND_URL` in environment
   - Check frontend origin matches

3. **Email Not Sent**
   - Check microservice logs
   - Verify email address format
   - Check network connectivity

4. **Backend Integration Issues**
   - Verify microservice URL in backend config
   - Check if RestTemplate bean is configured
   - Ensure microservice is running

### Debug Mode
Enable detailed logging by setting:
```env
LOG_LEVEL=debug
```

## 📈 Performance & Scaling

### Current Features
- Async email processing
- Non-blocking operations
- Graceful error handling
- Health monitoring

### Future Enhancements
- Email queuing system
- Retry mechanisms
- Rate limiting
- Multiple email providers
- Template management system

## 🔗 Related Services

- **Backend**: Spring Boot application (port 8080)
- **Frontend**: React application (port 3000)
- **Database**: PostgreSQL (port 5433)
- **PDF Service**: Document generation microservice
- **Analytics Service**: Data analytics microservice

## 📞 Support

For issues or questions:
1. Check the logs for error details
2. Verify environment configuration
3. Test with the provided test script
4. Check backend integration settings

---

**Happy Emailing! 📧✨** 