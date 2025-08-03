const errorHandler = (err, req, res, next) => {
    console.error('Error:', err);
  
    // Default error
    let error = {
      message: err.message || 'Internal Server Error',
      status: err.status || 500
    };
  
    // Validation errors
    if (err.name === 'ValidationError') {
      error.message = 'Validation Error';
      error.status = 400;
      error.details = err.details;
    }
  
    // JWT errors
    if (err.name === 'JsonWebTokenError') {
      error.message = 'Invalid token';
      error.status = 401;
    }
  
    if (err.name === 'TokenExpiredError') {
      error.message = 'Token expired';
      error.status = 401;
    }
  
    res.status(error.status).json({
      success: false,
      error: error.message,
      ...(error.details && { details: error.details })
    });
  };
  
  module.exports = errorHandler;