import { DASHBOARD_STATS, APP_NAME } from "../utils/constants";

function Dashboard() {
  return (
    <div className="dashboard">
      <header className="dashboard__header">
        <h2>Dashboard</h2>
        <p className="dashboard__subtitle">
          Key metrics overview for {APP_NAME}
        </p>
      </header>

      <section className="dashboard__stats">
        {DASHBOARD_STATS.map((stat) => (
          <div key={stat.id} className="stat-card">
            <p className="stat-card__label">{stat.label}</p>
            <p className="stat-card__value">{stat.value}</p>
          </div>
        ))}
      </section>
    </div>
  );
}

export default Dashboard;
