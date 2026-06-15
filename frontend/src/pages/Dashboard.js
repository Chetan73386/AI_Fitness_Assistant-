import React from 'react';

function Dashboard() {
  return (
    <div className="container">
      <h1>Welcome to FitAI</h1>
      <p>Your personal AI-powered fitness assistant</p>
      
      <div className="grid">
        <div className="card">
          <h2>🏃 Fitness Tracking</h2>
          <p>Track your daily activities and workouts</p>
        </div>
        <div className="card">
          <h2>❤️ Health Metrics</h2>
          <p>Monitor BMI, calories, water intake, and sleep</p>
        </div>
        <div className="card">
          <h2>🎯 Goal Management</h2>
          <p>Set and achieve your fitness goals</p>
        </div>
        <div className="card">
          <h2>🤖 AI Assistant</h2>
          <p>Get personalized fitness recommendations</p>
        </div>
      </div>

      <div className="card" style={{ marginTop: '2rem' }}>
        <h2>Quick Stats</h2>
        <div className="grid">
          <div>
            <h3>0</h3>
            <p>Activities This Week</p>
          </div>
          <div>
            <h3>0</h3>
            <p>Goals Completed</p>
          </div>
          <div>
            <h3>0 L</h3>
            <p>Water Intake</p>
          </div>
          <div>
            <h3>0 hrs</h3>
            <p>Sleep</p>
          </div>
        </div>
      </div>
    </div>
  );
}

export default Dashboard;
