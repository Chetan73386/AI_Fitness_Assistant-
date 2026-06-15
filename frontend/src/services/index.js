import apiClient from './apiClient';

export const userService = {
  register: (userData) => apiClient.post('/users/register', userData),
  login: (email, password) => apiClient.post('/users/login', { email, password }),
  getProfile: () => apiClient.get('/users/profile'),
  updateProfile: (userData) => apiClient.put('/users/profile', userData)
};

export const fitnessService = {
  logActivity: (activity) => apiClient.post('/fitness/activities', activity),
  getActivities: () => apiClient.get('/fitness/activities'),
  deleteActivity: (id) => apiClient.delete(`/fitness/activities/${id}`)
};

export const healthMetricsService = {
  calculateBMI: (height, weight) => apiClient.post('/health/bmi', { height, weight }),
  logWaterIntake: (amount) => apiClient.post('/health/water-intake', { amount }),
  logSleep: (sleepData) => apiClient.post('/health/sleep', sleepData),
  getMetrics: () => apiClient.get('/health/metrics')
};

export const goalsService = {
  createGoal: (goal) => apiClient.post('/goals', goal),
  getGoals: () => apiClient.get('/goals'),
  updateGoal: (id, goal) => apiClient.put(`/goals/${id}`, goal),
  deleteGoal: (id) => apiClient.delete(`/goals/${id}`)
};

export const chatbotService = {
  sendMessage: (message) => apiClient.post('/chatbot/message', { message })
};
