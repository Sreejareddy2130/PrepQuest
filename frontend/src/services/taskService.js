import axios from 'axios';

const API_BASE_URL = 'http://localhost:8081/api/tasks';

// Create a dedicated axios instance for tasks with auth interceptor
const api = axios.create({
  baseURL: 'http://localhost:8081/api',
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

const taskService = {
  // Create a new task
  createTask: async (taskData) => {
    try {
      const response = await api.post('/tasks', taskData);
      return response.data;
    } catch (error) {
      console.error('Error creating task:', error);
      throw error;
    }
  },

  // Get all tasks for the current user
  getAllTasks: async () => {
    try {
      const response = await api.get('/tasks');
      return response.data;
    } catch (error) {
      console.error('Error fetching tasks:', error);
      throw error;
    }
  },

  // Get completed tasks
  getCompletedTasks: async () => {
    try {
      const response = await api.get('/tasks/completed');
      return response.data;
    } catch (error) {
      console.error('Error fetching completed tasks:', error);
      throw error;
    }
  },

  // Get pending tasks
  getPendingTasks: async () => {
    try {
      const response = await api.get('/tasks/pending');
      return response.data;
    } catch (error) {
      console.error('Error fetching pending tasks:', error);
      throw error;
    }
  },

  // Update a task
  updateTask: async (taskId, taskData) => {
    try {
      const response = await api.put(`/tasks/${taskId}`, taskData);
      return response.data;
    } catch (error) {
      console.error('Error updating task:', error);
      throw error;
    }
  },

  // Mark task as complete
  completeTask: async (taskId) => {
    try {
      const response = await api.put(`/tasks/${taskId}/complete`, {});
      return response.data;
    } catch (error) {
      console.error('Error completing task:', error);
      throw error;
    }
  },

  // Mark task as incomplete
  markIncomplete: async (taskId) => {
    try {
      const response = await api.put(`/tasks/${taskId}/incomplete`, {});
      return response.data;
    } catch (error) {
      console.error('Error marking task incomplete:', error);
      throw error;
    }
  },

  // Delete a task
  deleteTask: async (taskId) => {
    try {
      await api.delete(`/tasks/${taskId}`);
    } catch (error) {
      console.error('Error deleting task:', error);
      throw error;
    }
  },
};

export default taskService;
