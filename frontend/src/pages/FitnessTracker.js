import React, { useState } from 'react';

function FitnessTracker() {
  const [activities, setActivities] = useState([]);
  const [formData, setFormData] = useState({
    type: 'Walking',
    duration: '',
    distance: '',
    caloriesBurned: ''
  });

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value
    }));
  };

  const handleAddActivity = (e) => {
    e.preventDefault();
    if (formData.duration) {
      setActivities([...activities, { ...formData, id: Date.now() }]);
      setFormData({
        type: 'Walking',
        duration: '',
        distance: '',
        caloriesBurned: ''
      });
    }
  };

  return (
    <div className="container">
      <h1>Fitness Tracker</h1>
      
      <div className="grid">
        <div className="card">
          <h2>Log Activity</h2>
          <form onSubmit={handleAddActivity}>
            <select
              name="type"
              value={formData.type}
              onChange={handleChange}
            >
              <option value="Walking">Walking</option>
              <option value="Running">Running</option>
              <option value="Cycling">Cycling</option>
              <option value="Gym">Gym Workout</option>
              <option value="Yoga">Yoga</option>
            </select>
            <input
              type="number"
              name="duration"
              placeholder="Duration (minutes)"
              value={formData.duration}
              onChange={handleChange}
              required
            />
            <input
              type="number"
              name="distance"
              placeholder="Distance (km)"
              value={formData.distance}
              onChange={handleChange}
            />
            <input
              type="number"
              name="caloriesBurned"
              placeholder="Calories Burned"
              value={formData.caloriesBurned}
              onChange={handleChange}
            />
            <button type="submit">Add Activity</button>
          </form>
        </div>

        <div className="card">
          <h2>Recent Activities</h2>
          {activities.length === 0 ? (
            <p>No activities logged yet</p>
          ) : (
            <ul style={{ listStyle: 'none', padding: 0 }}>
              {activities.map(activity => (
                <li key={activity.id} style={{ paddingBottom: '1rem', borderBottom: '1px solid #eee' }}>
                  <strong>{activity.type}</strong> - {activity.duration} mins
                  {activity.distance && <p>Distance: {activity.distance} km</p>}
                  {activity.caloriesBurned && <p>Calories: {activity.caloriesBurned}</p>}
                </li>
              ))}
            </ul>
          )}
        </div>
      </div>
    </div>
  );
}

export default FitnessTracker;
