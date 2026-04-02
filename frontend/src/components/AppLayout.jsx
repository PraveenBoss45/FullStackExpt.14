import { Link, Outlet, useNavigate } from 'react-router-dom'
import { clearLoggedInUser, getLoggedInUser } from '../auth'

export default function AppLayout() {
  const navigate = useNavigate()
  const currentUser = getLoggedInUser()

  const handleLogout = () => {
    clearLoggedInUser()
    navigate('/login')
  }

  return (
    <div className="app-shell">
      <section className="hero-card">
        <p className="eyebrow">FSAD Experiment 14</p>
        <h1>User Authentication & Session Management</h1>
        <p className="hero-copy">
          Register, login, protect routes, and load full profile details from the backend database.
        </p>
      </section>

      <nav className="top-nav">
        <Link to="/home">Home</Link>
        <Link to="/profile">Profile</Link>
        <button type="button" onClick={handleLogout}>
          Logout
        </button>
      </nav>

      {currentUser && (
        <p className="welcome-banner">
          Logged in as <strong>{currentUser.username}</strong>
        </p>
      )}

      <Outlet />
    </div>
  )
}
