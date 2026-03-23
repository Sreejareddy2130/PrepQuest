import axios from 'axios';

const API_BASE_URL = 'http://localhost:8081/api';

// Create axios instance with auth interceptor
const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
  withCredentials: true,
});

// Add auth interceptor
api.interceptors.request.use((config) => {
  const token = localStorage.getItem('token');
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

const questionProgressService = {
  // Start attempting a question
  startQuestion: async (questionId) => {
    try {
      const response = await api.post(`/question-progress/start/${questionId}`);
      return response.data;
    } catch (error) {
      console.error('Error starting question:', error);
      throw error;
    }
  },

  // Mark question as solved
  solveQuestion: async (questionId, isCorrect) => {
    try {
      const response = await api.post(
        `/question-progress/solve/${questionId}`,
        {},
        { params: { isCorrect } }
      );
      return response.data;
    } catch (error) {
      console.error('Error solving question:', error);
      throw error;
    }
  },

  // Get solved questions
  getSolvedQuestions: async () => {
    try {
      const response = await api.get('/question-progress/solved');
      return response.data;
    } catch (error) {
      console.error('Error fetching solved questions:', error);
      throw error;
    }
  },

  // Get pending questions
  getPendingQuestions: async () => {
    try {
      const response = await api.get('/question-progress/pending');
      return response.data;
    } catch (error) {
      console.error('Error fetching pending questions:', error);
      throw error;
    }
  },

  // Get user progress
  getUserProgress: async () => {
    try {
      const response = await api.get('/question-progress/progress');
      return response.data;
    } catch (error) {
      console.error('Error fetching user progress:', error);
      throw error;
    }
  },

  // Get statistics
  getStats: async () => {
    try {
      const response = await api.get('/question-progress/stats');
      return response.data;
    } catch (error) {
      console.error('Error fetching stats:', error);
      throw error;
    }
  },
};

export default questionProgressService;
