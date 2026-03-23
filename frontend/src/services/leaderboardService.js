import api from './api'

export const leaderboardAPI = {
  // Get top 10 leaderboard entries
  getTopTen: () => api.get('/leaderboard/top/10'),

  // Get top 50 leaderboard entries
  getTopFifty: () => api.get('/leaderboard/top/50'),

  // Get top 100 leaderboard entries
  getTopHundred: () => api.get('/leaderboard/top/100'),

  // Get user's rank and stats
  getUserRank: () => api.get('/leaderboard/user-rank'),

  // Get nearby ranks (user's position with neighbors)
  getNearbyRanks: (limit = 5) => api.get(`/leaderboard/nearby?limit=${limit}`),

  // Get leaderboard filtered by category
  getByCategory: (category, limit = 50) => 
    api.get(`/leaderboard/category/${category}?limit=${limit}`),

  // Get leaderboard filtered by time period (WEEKLY, MONTHLY, ALL_TIME)
  getByPeriod: (period = 'ALL_TIME', limit = 50) => 
    api.get(`/leaderboard/period/${period}?limit=${limit}`),

  // Get user details including achievements and badges
  getUserDetails: (userId) => api.get(`/leaderboard/user/${userId}`),

  // Get current user's detailed leaderboard position
  getMyDetails: () => api.get('/leaderboard/me'),

  // Get leaderboard statistics (total users, average score, etc.)
  getStats: () => api.get('/leaderboard/stats'),
}

export default leaderboardAPI
