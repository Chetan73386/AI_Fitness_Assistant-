import React from 'react';
import { Link } from 'react-router-dom';

function Navigation() {
  return (
    <nav>
      <h1 style={{ margin: 0 }}>FitAI</h1>
      <div>
        <Link to="/">Dashboard</Link>
        <Link to="/fitness-tracker">Fitness Tracker</Link>
        <Link to="/health-metrics">Health Metrics</Link>
        <Link to="/goals">Goals</Link>
        <Link to="/login">Logout</Link>
      </div>
    </nav>
  );
}

export default Navigation;
