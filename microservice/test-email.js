const axios = require('axios');

// Test configuration
const MICROSERVICE_URL = 'http://localhost:3001';
const TEST_EMAIL = 'test@example.com'; // Replace with your test email

// Test welcome email
async function testWelcomeEmail() {
  try {
    console.log('🧪 Testing Welcome Email Service...');
    
    const response = await axios.post(`${MICROSERVICE_URL}/api/email/welcome-employee`, {
      employeeEmail: TEST_EMAIL,
      employeeName: 'John Doe',
      employeeId: 'EMP001',
      department: 'Engineering',
      position: 'Software Developer',
      managerName: 'Jane Smith',
      companyName: 'TechCorp Inc.'
    });

    console.log('✅ Welcome email test successful!');
    console.log('Response:', response.data);
    
  } catch (error) {
    console.error('❌ Welcome email test failed:');
    if (error.response) {
      console.error('Status:', error.response.status);
      console.error('Data:', error.response.data);
    } else {
      console.error('Error:', error.message);
    }
  }
}

// Test general email
async function testGeneralEmail() {
  try {
    console.log('\n🧪 Testing General Email Service...');
    
    const response = await axios.post(`${MICROSERVICE_URL}/api/email/send`, {
      to: TEST_EMAIL,
      subject: 'Test Email from HR System',
      htmlContent: '<h1>Test Email</h1><p>This is a test email from the HR system.</p>',
      textContent: 'Test Email\n\nThis is a test email from the HR system.'
    });

    console.log('✅ General email test successful!');
    console.log('Response:', response.data);
    
  } catch (error) {
    console.error('❌ General email test failed:');
    if (error.response) {
      console.error('Status:', error.response.status);
      console.error('Data:', error.response.data);
    } else {
      console.error('Error:', error.message);
    }
  }
}

// Test health check
async function testHealthCheck() {
  try {
    console.log('\n🏥 Testing Health Check...');
    
    const response = await axios.get(`${MICROSERVICE_URL}/api/email/health`);
    
    console.log('✅ Health check successful!');
    console.log('Response:', response.data);
    
  } catch (error) {
    console.error('❌ Health check failed:');
    if (error.response) {
      console.error('Status:', error.response.status);
      console.error('Data:', error.response.data);
    } else {
      console.error('Error:', error.message);
    }
  }
}

// Run all tests
async function runAllTests() {
  console.log('🚀 Starting Email Microservice Tests...\n');
  
  await testHealthCheck();
  await testWelcomeEmail();
  await testGeneralEmail();
  
  console.log('\n✨ All tests completed!');
}

// Run tests if this file is executed directly
if (require.main === module) {
  runAllTests().catch(console.error);
}

module.exports = {
  testWelcomeEmail,
  testGeneralEmail,
  testHealthCheck
}; 