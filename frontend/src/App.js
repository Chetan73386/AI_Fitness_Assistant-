import React from 'react';
import './App.css';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Navigation from './components/Navigation';
import Dashboard from './pages/Dashboard';
import Login from './pages/Login';
import Register from './pages/Register';
import FitnessTracker from './pages/FitnessTracker';
import HealthMetrics from './pages/HealthMetrics';
import Goals from './pages/Goals';
import ChatBot from './components/ChatBot';

function App() {
  return (
    <Router>
      <div className="App">
        <Navigation />
        <Routes>
          <Route path="/" element={<Dashboard />} />
          <Route path="/login" element={<Login />} />
          <Route path="/register" element={<Register />} />
          <Route path="/fitness-tracker" element={<FitnessTracker />} />
          <Route path="/health-metrics" element={<HealthMetrics />} />
          <Route path="/goals" element={<Goals />} />
        </Routes>
        <ChatBot />
      </div>
    </Router>
  );
}

export default App;
