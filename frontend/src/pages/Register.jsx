import { useState } from 'react'
import { Link, useNavigate } from 'react-router-dom'
import api from '../api'

const emptyRegister = {
  fullName: '',
  username: '',
  email: '',
  password: '',
}

export default function Register() {
  const [formData, setFormData] = useState(emptyRegister)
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
      await api.post('/auth/register', formData)
      setStatusMessage('Registration successful. Redirecting to login...')
      setErrorMessage('')
      setFormData(emptyRegister)
      setTimeout(() => navigate('/login'), 900)
    } catch (error) {
      setStatusMessage('')
      setErrorMessage(resolveError(error, 'Unable to register'))
    }
  }

  return (
    <div className="auth-shell">
      <section className="auth-card">
        <p className="panel-tag">Register</p>
        <h2>Create account</h2>
        <form className="auth-form" onSubmit={handleSubmit}>
          <label>
            Full Name
            <input name="fullName" value={formData.fullName} onChange={handleChange} placeholder="Enter full name" required />
          </label>
          <label>
            Username
            <input name="username" value={formData.username} onChange={handleChange} placeholder="Choose a username" required />
          </label>
          <label>
            Email
            <input name="email" type="email" value={formData.email} onChange={handleChange} placeholder="Enter email" required />
          </label>
          <label>
            Password
            <input name="password" type="password" value={formData.password} onChange={handleChange} placeholder="Create password" required />
          </label>
          <button className="primary-button" type="submit">
            Register
          </button>
        </form>

        <p className="auth-link">
          Already registered? <Link to="/login">Login here</Link>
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
