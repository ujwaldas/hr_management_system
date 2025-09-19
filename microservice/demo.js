const express = require('express');
const nodemailer = require('nodemailer');
require('dotenv').config();

// Simple demo server to test email functionality
const app = express();
const PORT = 3002;

app.use(express.json());

// Mock email service for demo (no real emails sent)
const mockEmailService = {
  sendWelcomeEmail: async (employeeData) => {
    console.log('📧 Welcome Email Sent (Demo Mode):');
    console.log('To:', employeeData.employeeEmail);
    console.log('Subject: Welcome to HR Management System!');
    console.log('Employee:', employeeData.employeeName);
    console.log('ID:', employeeData.employeeId);
    console.log('Department:', employeeData.department);
    console.log('Position:', employeeData.position);
    console.log('---');
    
    return {
      success: true,
      messageId: 'demo-' + Date.now(),
      message: 'Welcome email sent successfully (Demo Mode)'
    };
  }
};

// Demo endpoint to simulate employee creation
app.post('/demo/create-employee', async (req, res) => {
  try {
    const { firstName, lastName, email, department, position } = req.body;
    
    if (!firstName || !lastName || !email) {
      return res.status(400).json({
        error: 'Missing required fields: firstName, lastName, email'
      });
    }

    // Simulate employee creation
    const employee = {
      employeeId: 'EMP' + Math.floor(Math.random() * 1000).toString().padStart(3, '0'),
      firstName,
      lastName,
      email,
      department: department || 'General',
      position: position || 'Employee',
      hireDate: new Date().toISOString().split('T')[0]
    };

    console.log('👤 Employee Created (Demo):', employee);

    // Send welcome email
    const emailResult = await mockEmailService.sendWelcomeEmail({
      employeeEmail: employee.email,
      employeeName: `${employee.firstName} ${employee.lastName}`,
      employeeId: employee.employeeId,
      department: employee.department,
      position: employee.position
    });

    res.json({
      success: true,
      message: 'Employee created and welcome email sent',
      employee,
      emailResult
    });

  } catch (error) {
    console.error('Demo error:', error);
    res.status(500).json({
      error: 'Demo failed',
      details: error.message
    });
  }
});

// Demo dashboard
app.get('/demo', (req, res) => {
  res.send(`
    <!DOCTYPE html>
    <html>
    <head>
        <title>Email Microservice Demo</title>
        <style>
            body { font-family: Arial, sans-serif; max-width: 800px; margin: 50px auto; padding: 20px; }
            .form-group { margin: 15px 0; }
            label { display: block; margin-bottom: 5px; font-weight: bold; }
            input, select { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
            button { background: #007bff; color: white; padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer; }
            button:hover { background: #0056b3; }
            .result { margin-top: 20px; padding: 15px; background: #f8f9fa; border-radius: 4px; }
        </style>
    </head>
    <body>
        <h1>📧 Email Microservice Demo</h1>
        <p>This demo simulates creating an employee and sending a welcome email.</p>
        
        <form id="employeeForm">
            <div class="form-group">
                <label>First Name:</label>
                <input type="text" id="firstName" required>
            </div>
            
            <div class="form-group">
                <label>Last Name:</label>
                <input type="text" id="lastName" required>
            </div>
            
            <div class="form-group">
                <label>Email:</label>
                <input type="email" id="email" required>
            </div>
            
            <div class="form-group">
                <label>Department:</label>
                <select id="department">
                    <option value="Engineering">Engineering</option>
                    <option value="Marketing">Marketing</option>
                    <option value="Sales">Sales</option>
                    <option value="HR">HR</option>
                    <option value="Finance">Finance</option>
                </select>
            </div>
            
            <div class="form-group">
                <label>Position:</label>
                <input type="text" id="position" placeholder="e.g., Software Developer">
            </div>
            
            <button type="submit">Create Employee & Send Welcome Email</button>
        </form>
        
        <div id="result" class="result" style="display: none;"></div>
        
        <script>
            document.getElementById('employeeForm').addEventListener('submit', async (e) => {
                e.preventDefault();
                
                const formData = {
                    firstName: document.getElementById('firstName').value,
                    lastName: document.getElementById('lastName').value,
                    email: document.getElementById('email').value,
                    department: document.getElementById('department').value,
                    position: document.getElementById('position').value
                };
                
                try {
                    const response = await fetch('/demo/create-employee', {
                        method: 'POST',
                        headers: { 'Content-Type': 'application/json' },
                        body: JSON.stringify(formData)
                    });
                    
                    const result = await response.json();
                    
                    document.getElementById('result').innerHTML = \`
                        <h3>✅ Success!</h3>
                        <p><strong>Employee Created:</strong> \${result.employee.firstName} \${result.employee.lastName}</p>
                        <p><strong>Employee ID:</strong> \${result.employee.employeeId}</p>
                        <p><strong>Email:</strong> \${result.employee.email}</p>
                        <p><strong>Department:</strong> \${result.employee.department}</p>
                        <p><strong>Position:</strong> \${result.employee.position}</p>
                        <p><strong>Welcome Email:</strong> \${result.emailResult.message}</p>
                    \`;
                    
                    document.getElementById('result').style.display = 'block';
                    
                } catch (error) {
                    document.getElementById('result').innerHTML = \`
                        <h3>❌ Error</h3>
                        <p>\${error.message}</p>
                    \`;
                    document.getElementById('result').style.display = 'block';
                }
            });
        </script>
    </body>
    </html>
  `);
});

app.listen(PORT, () => {
  console.log(`
🚀 Email Microservice Demo Server Running!
📍 URL: http://localhost:${PORT}/demo
📧 Demo Endpoint: http://localhost:${PORT}/demo/create-employee

✨ Features:
   - Interactive web form for employee creation
   - Simulated welcome email sending
   - Real-time results display
   - No real emails sent (Demo Mode)

🔗 To test real email functionality:
   1. Configure .env file with email credentials
   2. Run the main microservice: npm run dev
   3. Use the test script: npm run test:email
  `);
}); 