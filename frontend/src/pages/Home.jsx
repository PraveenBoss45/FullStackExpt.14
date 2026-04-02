import { getLoggedInUser } from '../auth'

export default function Home() {
  const currentUser = getLoggedInUser()

  return (
    <section className="panel">
      <p className="panel-tag">Home</p>
      <h2>Welcome, {currentUser?.fullName}</h2>
      <p className="content-copy">
        Your login session was restored from localStorage. Visit the profile page to fetch and view your complete user details from the backend.
      </p>
    </section>
  )
}
