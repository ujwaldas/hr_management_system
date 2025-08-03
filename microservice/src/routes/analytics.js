const express = require('express');
const router = express.Router();

// Analytics endpoint
router.get('/dashboard', async (req, res) => {
  try {
    // Mock analytics data
    const analyticsData = {
      totalEmployees: 150,
      activeEmployees: 145,
      totalSalary: 750000,
      pendingLeaves: 12,
      approvedLeaves: 45,
      attendanceRate: 95.5
    };
    
    res.status(200).json(analyticsData);
  } catch (error) {
    console.error('Analytics failed:', error);
    res.status(500).json({
      error: 'Failed to fetch analytics'
    });
  }
});

module.exports = router;