import { useEffect, useState } from 'react'
import api from '../api'
import { getLoggedInUser } from '../auth'

export default function Profile() {
  const [profile, setProfile] = useState(null)
  const [loading, setLoading] = useState(true)
  const [errorMessage, setErrorMessage] = useState('')
  const currentUser = getLoggedInUser()

  useEffect(() => {
    const fetchProfile = async () => {
      try {
        const response = await api.get(`/users/${currentUser.id}`)
        setProfile(response.data)
        setErrorMessage('')
      } catch (error) {
        setErrorMessage(resolveError(error, 'Unable to load profile'))
      } finally {
        setLoading(false)
      }
    }

    fetchProfile()
  }, [currentUser.id])

  return (
    <section className="panel">
      <p className="panel-tag">Profile</p>
      <h2>User Profile</h2>

      {loading ? (
        <p className="content-copy">Loading user profile...</p>
      ) : errorMessage ? (
        <p className="status error">{errorMessage}</p>
      ) : (
        <div className="profile-grid">
          <div className="profile-item">
            <span>User ID</span>
            <strong>{profile.id}</strong>
          </div>
          <div className="profile-item">
            <span>Full Name</span>
            <strong>{profile.fullName}</strong>
          </div>
          <div className="profile-item">
            <span>Username</span>
            <strong>{profile.username}</strong>
          </div>
          <div className="profile-item">
            <span>Email</span>
            <strong>{profile.email}</strong>
          </div>
        </div>
      )}
    </section>
  )
}

function resolveError(error, fallbackMessage) {
  return error?.response?.data?.message || fallbackMessage
}
