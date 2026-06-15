import React, { useState } from 'react';

function Goals() {
  const [goals, setGoals] = useState([]);
  const [formData, setFormData] = useState({
    type: 'Weight Loss',
    target: '',
    deadline: ''
  });

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value
    }));
  };

  const handleAddGoal = (e) => {
    e.preventDefault();
    if (formData.target) {
      setGoals([...goals, { ...formData, id: Date.now(), progress: 0 }]);
      setFormData({
        type: 'Weight Loss',
        target: '',
        deadline: ''
      });
    }
  };

  return (
    <div className="container">
      <h1>Goal Management</h1>
      
      <div className="grid">
        <div className="card">
          <h2>Create New Goal</h2>
          <form onSubmit={handleAddGoal}>
            <select
              name="type"
              value={formData.type}
              onChange={handleChange}
            >
              <option value="Weight Loss">Weight Loss</option>
              <option value="Weight Gain">Weight Gain</option>
              <option value="Daily Steps">Daily Steps</option>
              <option value="Water Intake">Water Intake</option>
            </select>
            <input
              type="text"
              name="target"
              placeholder="Target Value"
              value={formData.target}
              onChange={handleChange}
              required
            />
            <input
              type="date"
              name="deadline"
              value={formData.deadline}
              onChange={handleChange}
              required
            />
            <button type="submit">Add Goal</button>
          </form>
        </div>

        <div className="card">
          <h2>Your Goals</h2>
          {goals.length === 0 ? (
            <p>No goals set yet. Create one to get started!</p>
          ) : (
            <ul style={{ listStyle: 'none', padding: 0 }}>
              {goals.map(goal => (
                <li key={goal.id} style={{ paddingBottom: '1rem', borderBottom: '1px solid #eee' }}>
                  <strong>{goal.type}</strong>
                  <p>Target: {goal.target}</p>
                  <p>Deadline: {goal.deadline}</p>
                  <div style={{
                    backgroundColor: '#f0f0f0',
                    borderRadius: '4px',
                    height: '10px',
                    marginTop: '0.5rem',
                    overflow: 'hidden'
                  }}>
                    <div style={{
                      backgroundColor: '#61dafb',
                      height: '100%',
                      width: `${goal.progress}%`
                    }}></div>
                  </div>
                  <p style={{ fontSize: '0.9rem', margin: '0.5rem 0 0 0' }}>Progress: {goal.progress}%</p>
                </li>
              ))}
            </ul>
          )}
        </div>
      </div>
    </div>
  );
}

export default Goals;
