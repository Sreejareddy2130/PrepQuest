import api from './api'

export const aptitudeAPI = {
  // Get all aptitude questions with optional filters
  getAll: (filters = {}) => {
    const params = new URLSearchParams()
    if (filters.category) params.append('category', filters.category)
    if (filters.difficulty) params.append('difficulty', filters.difficulty)
    if (filters.page) params.append('page', filters.page)
    if (filters.size) params.append('size', filters.size || 20)
    
    const url = `/aptitude${params.toString() ? '?' + params.toString() : ''}`
    return api.get(url)
  },

  // Get single aptitude question by ID
  getById: (id) => api.get(`/aptitude/${id}`),

  // Get questions by category (QUANTITATIVE, LOGICAL, VERBAL)
  getByCategory: (category) => api.get(`/aptitude/category/${category}`),

  // Get questions by difficulty (EASY, MEDIUM, HARD)
  getByDifficulty: (difficulty) => api.get(`/aptitude/difficulty/${difficulty}`),

  // Submit answer to aptitude question
  submitAnswer: (questionId, selectedAnswer) => 
    api.post(`/aptitude/${questionId}/answer`, { selectedAnswer }),

  // Get user's progress on aptitude questions
  getUserProgress: () => api.get('/aptitude/user-progress'),

  // Get specific question progress
  getQuestionProgress: (questionId) => api.get(`/aptitude/${questionId}/progress`),

  // Get statistics for current user's aptitude performance
  getStats: () => api.get('/aptitude/stats'),

  // Admin: Create new aptitude question
  createQuestion: (questionData) => 
    api.post('/admin/aptitude', questionData),

  // Admin: Update existing aptitude question
  updateQuestion: (id, questionData) => 
    api.put(`/admin/aptitude/${id}`, questionData),

  // Admin: Delete aptitude question
  deleteQuestion: (id) => api.delete(`/admin/aptitude/${id}`),

  // Admin: Get all questions for management
  getAllForAdmin: (page = 0, size = 20) => 
    api.get(`/admin/aptitude?page=${page}&size=${size}`),
}

export default aptitudeAPI
