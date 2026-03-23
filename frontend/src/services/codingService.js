import api from './api'

export const codingAPI = {
  // Get all coding questions with optional filters
  getAll: (filters = {}) => {
    const params = new URLSearchParams()
    if (filters.difficulty) params.append('difficulty', filters.difficulty)
    if (filters.topic) params.append('topic', filters.topic)
    if (filters.companyTag) params.append('companyTag', filters.companyTag)
    if (filters.page) params.append('page', filters.page)
    if (filters.size) params.append('size', filters.size || 20)
    
    const url = `/coding${params.toString() ? '?' + params.toString() : ''}`
    return api.get(url)
  },

  // Get single coding question by ID
  getById: (id) => api.get(`/coding/${id}`),

  // Get coding questions by difficulty (EASY, MEDIUM, HARD)
  getByDifficulty: (difficulty) => api.get(`/coding/difficulty/${difficulty}`),

  // Get coding questions by topic
  getByTopic: (topic) => api.get(`/coding/topic/${topic}`),

  // Get coding questions by company tag
  getByCompany: (company) => api.get(`/coding/company/${company}`),

  // Submit code solution to coding question
  submitSolution: (questionId, code, language = 'java') => 
    api.post(`/coding/${questionId}/submit`, { code, language }),

  // Get user's progress on coding questions
  getUserProgress: () => api.get('/coding/user-progress'),

  // Get specific question progress/submissions
  getQuestionProgress: (questionId) => api.get(`/coding/${questionId}/progress`),

  // Get test case results
  getTestResults: (submissionId) => api.get(`/coding/submissions/${submissionId}/results`),

  // Get statistics for current user's coding performance
  getStats: () => api.get('/coding/stats'),

  // Get all available topics
  getTopics: () => api.get('/coding/topics'),

  // Get all available companies
  getCompanies: () => api.get('/coding/companies'),

  // Admin: Create new coding question
  createQuestion: (questionData) => 
    api.post('/admin/coding', questionData),

  // Admin: Update existing coding question
  updateQuestion: (id, questionData) => 
    api.put(`/admin/coding/${id}`, questionData),

  // Admin: Delete coding question
  deleteQuestion: (id) => api.delete(`/admin/coding/${id}`),

  // Admin: Get all questions for management
  getAllForAdmin: (page = 0, size = 20) => 
    api.get(`/admin/coding?page=${page}&size=${size}`),

  // Admin: Add test case to question
  addTestCase: (questionId, testCase) => 
    api.post(`/admin/coding/${questionId}/test-cases`, testCase),

  // Admin: Delete test case
  deleteTestCase: (questionId, testCaseId) => 
    api.delete(`/admin/coding/${questionId}/test-cases/${testCaseId}`),
}

export default codingAPI
