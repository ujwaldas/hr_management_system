import axios from 'axios';

// Get API base URL from environment variables
const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080';
const MICROSERVICE_URL = process.env.REACT_APP_MICROSERVICE_URL || 'http://localhost:3001';

// Create axios instance with default config
const apiClient = axios.create({
  baseURL: API_BASE_URL,
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Request interceptor to add auth token
apiClient.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// Response interceptor for error handling
apiClient.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      // Handle unauthorized access
      localStorage.removeItem('token');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);

// API service functions
export const dashboardAPI = {
  getStats: () => apiClient.get('/api/reports/dashboard'),
  getRecentActivities: () => apiClient.get('/api/reports/recent-activities'),
};

export const authAPI = {
  login: (credentials) => apiClient.post('/api/auth/login', credentials),
  register: (userData) => apiClient.post('/api/auth/register', userData),
  getCurrentUser: () => apiClient.get('/api/auth/me'),
};

export const employeeAPI = {
  getAll: (page = 0, size = 10) => apiClient.get(`/api/employees?page=${page}&size=${size}`),
  getById: (id) => apiClient.get(`/api/employees/${id}`),
  create: (employee) => apiClient.post('/api/employees', employee),
  update: (id, employee) => apiClient.put(`/api/employees/${id}`, employee),
  delete: (id) => apiClient.delete(`/api/employees/${id}`),
};

export const leaveAPI = {
  getAll: () => apiClient.get('/api/leaves'),
  getById: (id) => apiClient.get(`/api/leaves/${id}`),
  create: (leave) => apiClient.post('/api/leaves', leave),
  update: (id, leave) => apiClient.put(`/api/leaves/${id}`, leave),
  approve: (id) => apiClient.post(`/api/leaves/${id}/approve`),
  reject: (id) => apiClient.post(`/api/leaves/${id}/reject`),
};

export default apiClient; 