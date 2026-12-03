import { Link } from 'react-router'
import { useAuth } from '../auth/AuthContext.jsx'

// Shows "Log in" when logged out, and the user's first name with "Log out" when logged in.
export default function AuthNav() {
  const { user, logout } = useAuth()

  if (!user) {
    return <Link className="auth-nav-link" to="/login">Log in</Link>
  }

  return (
    <span className="auth-nav">
      <span className="auth-nav-name">Hi, {user.name.split(' ')[0]}</span>
      <button className="auth-nav-logout" type="button" onClick={logout}>Log out</button>
    </span>
  )
}
