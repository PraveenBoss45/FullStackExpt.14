import { Navigate, Outlet } from 'react-router-dom'
import { getLoggedInUser } from '../auth'

export default function ProtectedRoute() {
  const currentUser = getLoggedInUser()
  return currentUser ? <Outlet /> : <Navigate to="/login" replace />
}
