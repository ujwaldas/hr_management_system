const express = require('express');
const router = express.Router();

// Send email endpoint
router.post('/send', async (req, res) => {
  try {
    const { to, subject, template, data } = req.body;
    
    // Mock email sending for now
    console.log('Sending email:', { to, subject, template, data });
    
    res.status(200).json({
      success: true,
      message: 'Email sent successfully',
      messageId: 'mock-message-id'
    });
  } catch (error) {
    console.error('Email sending failed:', error);
    res.status(500).json({
      success: false,
      error: 'Failed to send email'
    });
  }
});

module.exports = router;