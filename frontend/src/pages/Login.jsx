import { useLocation, useNavigate } from 'react-router'
import LoginForm from '../components/LoginForm.jsx'

export default function Login() {
  const navigate = useNavigate()
  const location = useLocation()

  return (
    <section className="auth-page">
      <div className="auth-card">
        <h1>Welcome back</h1>
        <p className="auth-lede">Log in to pick up where you left off.</p>
        <LoginForm onSuccess={(user) => {
            const path = user.role === "ADMIN" ? "/admin" : "/";
            navigate(location.state?.from ?? path, { replace: true });
          }
        } />
      </div>
    </section>
  )
}