import { useState } from 'react'
import { Link, useNavigate } from 'react-router-dom'
import api from '../api'
import { saveLoggedInUser } from '../auth'

const emptyLogin = {
  username: '',
  password: '',
}

export default function Login() {
  const [formData, setFormData] = useState(emptyLogin)
  const [errorMessage, setErrorMessage] = useState('')
  const [statusMessage, setStatusMessage] = useState('')
  const navigate = useNavigate()

  const handleChange = (event) => {
    const { name, value } = event.target
    setFormData((current) => ({
      ...current,
      [name]: value,
    }))
  }

  const handleSubmit = async (event) => {
    event.preventDefault()

    try {
      const response = await api.post('/auth/login', formData)
      saveLoggedInUser(response.data)
      setStatusMessage('Login successful')
      setErrorMessage('')
      navigate('/home')
    } catch (error) {
      setStatusMessage('')
      setErrorMessage(resolveError(error, 'Unable to login'))
    }
  }

  return (
    <div className="auth-shell">
      <section className="auth-card">
        <p className="panel-tag">Login</p>
        <h2>Sign in</h2>
        <form className="auth-form" onSubmit={handleSubmit}>
          <label>
            Username
            <input name="username" value={formData.username} onChange={handleChange} placeholder="Enter username" required />
          </label>
          <label>
            Password
            <input name="password" type="password" value={formData.password} onChange={handleChange} placeholder="Enter password" required />
          </label>
          <button className="primary-button" type="submit">
            Login
          </button>
        </form>

        <p className="auth-link">
          New user? <Link to="/register">Create an account</Link>
        </p>

        {statusMessage && <p className="status success">{statusMessage}</p>}
        {errorMessage && <p className="status error">{errorMessage}</p>}
      </section>
    </div>
  )
}

function resolveError(error, fallbackMessage) {
  return error?.response?.data?.message || fallbackMessage
}
