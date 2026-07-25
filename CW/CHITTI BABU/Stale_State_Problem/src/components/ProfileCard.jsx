import React from "react";

function ProfileCard({ name, role, location, bio, skills, photo }) {
  return (
    <div className="profile-card">
      {/* Photo/Avatar */}
      <div className="avatar" style={{ backgroundImage: `url(${photo})` }}>
        {!photo && (
          <div className="avatar-initials">
            MB
          </div>
        )}
      </div>
      
      {/* Name */}
      <h2>{name}</h2>
      
      {/* Role */}
      <p className="role">{role}</p>
      
      {/* Location */}
      <p className="location">📍 {location}</p>
      
      {/* Bio/Description */}
      <div className="bio">
        <p>{bio}</p>
      </div>
      
      {/* Skills */}
      <div className="skills">
        <h3>Skills</h3>
        <div className="skill-tags">
          {skills.map((skill, index) => (
            <span key={index} className="skill-tag">
              {skill}
            </span>
          ))}
        </div>
      </div>
      
      {/* Connect Button */}
      <button className="connect-btn">Connect</button>
    </div>
  );
}

export default ProfileCard;
