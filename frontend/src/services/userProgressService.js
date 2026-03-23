import api from './api'

export const userProgressAPI = {
  // Get overall user progress
  getProgress: () => api.get('/user-progress'),

  // Get progress for specific module (APTITUDE, CODING, TASKS)
  getModuleProgress: (module) => api.get(`/user-progress/${module}`),

  // Get problem-solving statistics
  getStats: () => api.get('/user-progress/stats'),

  // Get weakest topics (areas needing improvement)
  getWeakestTopics: () => api.get('/user-progress/weak-topics'),

  // Get strongest topics (areas of expertise)
  getStrongestTopics: () => api.get('/user-progress/strong-topics'),

  // Get accuracy metrics
  getAccuracy: () => api.get('/user-progress/accuracy'),

  // Get recent activity
  getRecentActivity: (limit = 20) => api.get(`/user-progress/activity?limit=${limit}`),

  // Get achievements/badges
  getAchievements: () => api.get('/user-progress/achievements'),

  // Get streak information
  getStreak: () => api.get('/user-progress/streak'),

  // Update user progress (for specific submission)
  updateProgress: (submissionData) => api.post('/user-progress/update', submissionData),

  // Reset user progress (admin only)
  resetProgress: () => api.post('/user-progress/reset', {}),

  // Get comparison with leaderboard average
  getComparison: () => api.get('/user-progress/comparison'),

  // Get learning path recommendations
  getRecommendations: () => api.get('/user-progress/recommendations'),
}

export default userProgressAPI
