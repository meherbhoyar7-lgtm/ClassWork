import ProfileCard from "../components/ProfileCard";
import { getUser } from "../services/userService";

function Profile() {
  const user = getUser();

  return (
    <div className="dashboard">
      <header className="dashboard__header">
        <h2>Profile Page</h2>
      </header>

      <ProfileCard name={user.name} role={user.role} />
    </div>
  );
}

export default Profile;
