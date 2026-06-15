import React, { useState } from 'react';

function HealthMetrics() {
  const [metrics, setMetrics] = useState({
    height: 170,
    weight: 70,
    waterIntake: 1.5,
    waterGoal: 3,
    sleepHours: 7
  });

  const calculateBMI = () => {
    const heightM = metrics.height / 100;
    return (metrics.weight / (heightM * heightM)).toFixed(2);
  };

  const getBMICategory = () => {
    const bmi = calculateBMI();
    if (bmi < 18.5) return 'Underweight';
    if (bmi < 25) return 'Normal';
    if (bmi < 30) return 'Overweight';
    return 'Obese';
  };

  const waterProgress = (metrics.waterIntake / metrics.waterGoal) * 100;

  return (
    <div className="container">
      <h1>Health Metrics</h1>
      
      <div className="grid">
        <div className="card">
          <h2>BMI Calculator</h2>
          <div style={{ margin: '2rem 0' }}>
            <p>Height: {metrics.height} cm</p>
            <p>Weight: {metrics.weight} kg</p>
            <h3 style={{ color: '#61dafb', fontSize: '2rem' }}>{calculateBMI()}</h3>
            <p style={{ fontSize: '1.2rem' }}>{getBMICategory()}</p>
          </div>
        </div>

        <div className="card">
          <h2>Water Intake</h2>
          <div style={{ margin: '2rem 0' }}>
            <div style={{
              backgroundColor: '#f0f0f0',
              borderRadius: '8px',
              padding: '1rem',
              marginBottom: '1rem'
            }}>
              <div style={{
                height: '200px',
                backgroundColor: '#61dafb',
                borderRadius: '4px',
                width: `${waterProgress}%`,
                transition: 'width 0.3s'
              }}></div>
            </div>
            <p>{metrics.waterIntake}L / {metrics.waterGoal}L</p>
          </div>
        </div>

        <div className="card">
          <h2>Sleep Tracking</h2>
          <div style={{ margin: '2rem 0' }}>
            <h3 style={{ color: '#61dafb', fontSize: '2rem' }}>{metrics.sleepHours} hrs</h3>
            <p>Last night's sleep duration</p>
          </div>
        </div>

        <div className="card">
          <h2>Daily Summary</h2>
          <div style={{ textAlign: 'left' }}>
            <p>✅ Fitness Activity: Not logged</p>
            <p>✅ Water Goal: {waterProgress.toFixed(0)}%</p>
            <p>✅ Sleep: {metrics.sleepHours >= 7 ? 'Good' : 'Needs improvement'}</p>
            <p>✅ BMI: {getBMICategory()}</p>
          </div>
        </div>
      </div>
    </div>
  );
}

export default HealthMetrics;
