import api from './api'

export const adminAPI = {
  // ============ USER MANAGEMENT ============
  getAllUsers: (page = 0, size = 20) => 
    api.get(`/admin/users?page=${page}&size=${size}`),

  getUserById: (id) => api.get(`/admin/users/${id}`),

  updateUser: (id, userData) => api.put(`/admin/users/${id}`, userData),

  deleteUser: (id) => api.delete(`/admin/users/${id}`),

  resetUserPassword: (id, newPassword) => 
    api.post(`/admin/users/${id}/reset-password`, { newPassword }),

  assignRole: (id, role) => api.post(`/admin/users/${id}/role`, { role }),

  // ============ APTITUDE QUESTIONS ============
  // Get all aptitude questions for admin
  getAptitudeQuestions: (page = 0, size = 20) => 
    api.get(`/admin/aptitude?page=${page}&size=${size}`),

  getAptitudeQuestionById: (id) => api.get(`/admin/aptitude/${id}`),

  createAptitudeQuestion: (questionData) => 
    api.post('/admin/aptitude', questionData),

  updateAptitudeQuestion: (id, questionData) => 
    api.put(`/admin/aptitude/${id}`, questionData),

  deleteAptitudeQuestion: (id) => api.delete(`/admin/aptitude/${id}`),

  // Bulk import aptitude questions
  bulkImportAptitude: (questions) => 
    api.post('/admin/aptitude/bulk-import', { questions }),

  // ============ CODING QUESTIONS ============
  // Get all coding questions for admin
  getCodingQuestions: (page = 0, size = 20) => 
    api.get(`/admin/coding?page=${page}&size=${size}`),

  getCodingQuestionById: (id) => api.get(`/admin/coding/${id}`),

  createCodingQuestion: (questionData) => 
    api.post('/admin/coding', questionData),

  updateCodingQuestion: (id, questionData) => 
    api.put(`/admin/coding/${id}`, questionData),

  deleteCodingQuestion: (id) => api.delete(`/admin/coding/${id}`),

  // Manage test cases
  addTestCase: (questionId, testCase) => 
    api.post(`/admin/coding/${questionId}/test-cases`, testCase),

  updateTestCase: (questionId, testCaseId, testCase) => 
    api.put(`/admin/coding/${questionId}/test-cases/${testCaseId}`, testCase),

  deleteTestCase: (questionId, testCaseId) => 
    api.delete(`/admin/coding/${questionId}/test-cases/${testCaseId}`),

  // Bulk import coding questions
  bulkImportCoding: (questions) => 
    api.post('/admin/coding/bulk-import', { questions }),

  // ============ TASK MANAGEMENT ============
  // Get all tasks for admin
  getTasks: (page = 0, size = 20) => 
    api.get(`/admin/tasks?page=${page}&size=${size}`),

  getTaskById: (id) => api.get(`/admin/tasks/${id}`),

  createTask: (taskData) => api.post('/admin/tasks', taskData),

  updateTask: (id, taskData) => api.put(`/admin/tasks/${id}`, taskData),

  deleteTask: (id) => api.delete(`/admin/tasks/${id}`),

  // ============ REPORTS & ANALYTICS ============
  // Get system statistics
  getSystemStats: () => api.get('/admin/stats'),

  // Get user activity report
  getUserActivityReport: (startDate, endDate) => 
    api.get(`/admin/reports/user-activity?start=${startDate}&end=${endDate}`),

  // Get question performance report
  getQuestionPerformanceReport: () => 
    api.get('/admin/reports/question-performance'),

  // Get submission analytics
  getSubmissionAnalytics: (timeRange = 'WEEK') => 
    api.get(`/admin/analytics/submissions?range=${timeRange}`),

  // Get user progress report
  getUserProgressReport: () => api.get('/admin/reports/user-progress'),

  // Get engagement metrics
  getEngagementMetrics: () => api.get('/admin/analytics/engagement'),

  // ============ SYSTEM MANAGEMENT ============
  // Get system configuration
  getSystemConfig: () => api.get('/admin/config'),

  // Update system configuration
  updateSystemConfig: (config) => api.put('/admin/config', config),

  // Backup database
  backupDatabase: () => api.post('/admin/backup', {}),

  // Cleanup old submissions
  cleanupOldData: (daysOld = 90) => 
    api.post(`/admin/cleanup?days=${daysOld}`, {}),

  // ============ DATABASE MANAGEMENT ============
  // Seed database with sample data
  seedDatabase: (dataType = 'all') => 
    api.post(`/admin/seed?type=${dataType}`, {}),

  // Clear all data (use with caution)
  clearDatabase: () => api.delete('/admin/database/clear'),

  // Get database health status
  getHealthStatus: () => api.get('/admin/health'),
}

export default adminAPI
