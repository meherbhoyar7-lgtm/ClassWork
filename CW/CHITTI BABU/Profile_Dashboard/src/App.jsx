import React, { useState } from "react";
import ProfileCard from "/Users/meherbhoyar/Desktop/CHITTI BABU/Profile_Dashboard/src/ProfieCard.jsx";
import StatusPanel from "/Users/meherbhoyar/Desktop/CHITTI BABU/Profile_Dashboard/src/StatusPanel.jsx";
import "./index.css";

function App() {
  // Enhanced user data with all details
  const [user, setUser] = useState({
    name: "Meher Bhoyar",
    role: "Full-Stack Developer | KL University",
    status: "Active",
    location: "Tādepalle, Andhra Pradesh",
    bio: "Mastering React, Java & DSA. Building HomeEase startup. Gym 4x/week.",
    skills: ["React", "Java", "DSA", "Tailwind", "Git", "JavaScript"],
    photo: "https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=150&h=150&fit=crop&crop=face",
    connections: 124,
    projects: 5
  });

  // Update status function
  const updateStatus = (newStatus) => {
    setUser({ ...user, status: newStatus });
  };

  // Toggle profile edit mode
  const [isEditing, setIsEditing] = useState(false);

  return (
    <div className="app-container">
      {/* Professional Header */}
      <header className="dashboard-header">
        <h1 className="dashboard-title">Profile Dashboard</h1>
        <div className="header-actions">
          <button className="edit-btn" onClick={() => setIsEditing(!isEditing)}>
            {isEditing ? "Save" : "Edit"}
          </button>
        </div>
      </header>

      {/* Main Dashboard Grid */}
      <main className="dashboard-main">
        {/* Profile Section */}
        <section className="profile-section">
          <ProfileCard 
            name={user.name}
            role={user.role}
            status={user.status}
            location={user.location}
            bio={user.bio}
            skills={user.skills}
            photo={user.photo}
            connections={user.connections}
            projects={user.projects}
            isEditing={isEditing}
          />
        </section>

        {/* Status & Stats Section */}
        <section className="stats-section">
          <StatusPanel 
            status={user.status} 
            onUpdate={updateStatus}
            connections={user.connections}
            projects={user.projects}
          />
          
          {/* Quick Stats Cards */}
          <div className="stats-grid">
            <div className="stat-card">
              <div className="stat-number">{user.connections}</div>
              <div className="stat-label">Connections</div>
            </div>
            <div className="stat-card">
              <div className="stat-number">{user.projects}</div>
              <div className="stat-label">Projects</div>
            </div>
            <div className="stat-card">
              <div className="stat-number">4x/week</div>
              <div className="stat-label">Gym</div>
            </div>
          </div>
        </section>
      </main>
    </div>
  );
}

export default App;