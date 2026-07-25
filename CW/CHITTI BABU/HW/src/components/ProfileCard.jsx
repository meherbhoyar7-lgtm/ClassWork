function ProfileCard({ name, role }) {
  return (
    <div className="profile-card">
      <div className="profile-card__avatar">
        {name?.charAt(0)?.toUpperCase()}
      </div>
      <div>
        <h2 className="profile-card__name">{name}</h2>
        <p className="profile-card__role">{role}</p>
      </div>
    </div>
  );
}

export default ProfileCard;
