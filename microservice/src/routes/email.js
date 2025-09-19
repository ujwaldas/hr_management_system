const express = require('express');
const nodemailer = require('nodemailer');
const router = express.Router();

// Create transporter for sending emails
const createTransporter = () => {
  return nodemailer.createTransporter({
    service: process.env.EMAIL_SERVICE || 'gmail',
    auth: {
      user: process.env.EMAIL_USER,
      pass: process.env.EMAIL_PASSWORD
    }
  });
};

// Send welcome email to new employee
router.post('/welcome-employee', async (req, res) => {
  try {
    const { 
      employeeEmail, 
      employeeName, 
      employeeId, 
      department, 
      position,
      managerName,
      companyName = 'HR Management System'
    } = req.body;

    // Validate required fields
    if (!employeeEmail || !employeeName || !employeeId) {
      return res.status(400).json({
        success: false,
        error: 'Missing required fields: employeeEmail, employeeName, employeeId'
      });
    }

    const transporter = createTransporter();

    // Welcome email template
    const mailOptions = {
      from: process.env.EMAIL_USER,
      to: employeeEmail,
      subject: `Welcome to ${companyName} - Your Account Has Been Created!`,
      html: `
        <div style="font-family: Arial, sans-serif; max-width: 600px; margin: 0 auto; padding: 20px; background-color: #f8f9fa;">
          <div style="background-color: #ffffff; padding: 30px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1);">
            <div style="text-align: center; margin-bottom: 30px;">
              <h1 style="color: #2c3e50; margin: 0; font-size: 28px;">🎉 Welcome to ${companyName}!</h1>
              <p style="color: #7f8c8d; margin: 10px 0 0 0; font-size: 16px;">Your employee account has been successfully created</p>
            </div>
            
            <div style="background-color: #e8f5e8; padding: 20px; border-radius: 8px; margin-bottom: 25px;">
              <h2 style="color: #27ae60; margin: 0 0 15px 0; font-size: 20px;">📋 Employee Details</h2>
              <table style="width: 100%; border-collapse: collapse;">
                <tr>
                  <td style="padding: 8px 0; font-weight: bold; color: #2c3e50; width: 120px;">Employee ID:</td>
                  <td style="padding: 8px 0; color: #34495e;">${employeeId}</td>
                </tr>
                <tr>
                  <td style="padding: 8px 0; font-weight: bold; color: #2c3e50;">Name:</td>
                  <td style="padding: 8px 0; color: #34495e;">${employeeName}</td>
                </tr>
                <tr>
                  <td style="padding: 8px 0; font-weight: bold; color: #2c3e50;">Department:</td>
                  <td style="padding: 8px 0; color: #34495e;">${department || 'To be assigned'}</td>
                </tr>
                <tr>
                  <td style="padding: 8px 0; font-weight: bold; color: #2c3e50;">Position:</td>
                  <td style="padding: 8px 0; color: #34495e;">${position || 'To be assigned'}</td>
                </tr>
                <tr>
                  <td style="padding: 8px 0; font-weight: bold; color: #2c3e50;">Manager:</td>
                  <td style="padding: 8px 0; color: #34495e;">${managerName || 'To be assigned'}</td>
                </tr>
              </table>
            </div>

            <div style="background-color: #fff3cd; padding: 20px; border-radius: 8px; margin-bottom: 25px;">
              <h3 style="color: #856404; margin: 0 0 15px 0; font-size: 18px;">🚀 Next Steps</h3>
              <ul style="color: #856404; margin: 0; padding-left: 20px;">
                <li>Complete your profile information</li>
                <li>Set up your password</li>
                <li>Review company policies and guidelines</li>
                <li>Connect with your team members</li>
              </ul>
            </div>

            <div style="text-align: center; margin-top: 30px;">
              <p style="color: #7f8c8d; margin: 0; font-size: 14px;">
                If you have any questions, please contact your HR representative or manager.
              </p>
              <p style="color: #7f8c8d; margin: 10px 0 0 0; font-size: 14px;">
                Welcome aboard! We're excited to have you on our team.
              </p>
            </div>
          </div>
          
          <div style="text-align: center; margin-top: 20px;">
            <p style="color: #95a5a6; font-size: 12px;">
              This is an automated message from ${companyName}. Please do not reply to this email.
            </p>
          </div>
        </div>
      `,
      text: `
Welcome to ${companyName}!

Your employee account has been successfully created.

Employee Details:
- Employee ID: ${employeeId}
- Name: ${employeeName}
- Department: ${department || 'To be assigned'}
- Position: ${position || 'To be assigned'}
- Manager: ${managerName || 'To be assigned'}

Next Steps:
1. Complete your profile information
2. Set up your password
3. Review company policies and guidelines
4. Connect with your team members

If you have any questions, please contact your HR representative or manager.

Welcome aboard! We're excited to have you on our team.

This is an automated message from ${companyName}. Please do not reply to this email.
      `
    };

    // Send email
    const info = await transporter.sendMail(mailOptions);
    
    console.log('Welcome email sent successfully:', {
      messageId: info.messageId,
      to: employeeEmail,
      employeeName,
      employeeId
    });

    res.status(200).json({
      success: true,
      message: 'Welcome email sent successfully',
      messageId: info.messageId,
      to: employeeEmail,
      employeeName,
      employeeId
    });

  } catch (error) {
    console.error('Failed to send welcome email:', error);
    res.status(500).json({
      success: false,
      error: 'Failed to send welcome email',
      details: error.message
    });
  }
});

// Send general email endpoint
router.post('/send', async (req, res) => {
  try {
    const { to, subject, template, data, htmlContent, textContent } = req.body;
    
    if (!to || !subject) {
      return res.status(400).json({
        success: false,
        error: 'Missing required fields: to, subject'
      });
    }

    const transporter = createTransporter();

    const mailOptions = {
      from: process.env.EMAIL_USER,
      to: to,
      subject: subject,
      html: htmlContent || template,
      text: textContent
    };

    const info = await transporter.sendMail(mailOptions);
    
    console.log('Email sent successfully:', {
      messageId: info.messageId,
      to: to,
      subject: subject
    });

    res.status(200).json({
      success: true,
      message: 'Email sent successfully',
      messageId: info.messageId
    });

  } catch (error) {
    console.error('Email sending failed:', error);
    res.status(500).json({
      success: false,
      error: 'Failed to send email',
      details: error.message
    });
  }
});

// Health check for email service
router.get('/health', (req, res) => {
  res.status(200).json({
    status: 'OK',
    service: 'Email Service',
    timestamp: new Date().toISOString(),
    features: ['welcome-employee', 'general-email']
  });
});

module.exports = router;