import { useState } from 'react'
import { Link, useNavigate } from 'react-router'
import { useAuth } from '../auth/AuthContext.jsx'

export default function Signup() {
  const { register } = useAuth()
  const navigate = useNavigate()
  const [form, setForm] = useState({ name: '', email: '', password: '', confirm: '' })
  const [error, setError] = useState(null)
  const [busy, setBusy] = useState(false)

  const update = (field) => (e) => setForm({ ...form, [field]: e.target.value })

  async function handleSubmit(e) {
    e.preventDefault()
    if (form.password !== form.confirm) {
      setError('The two passwords don’t match. Type them again.')
      return
    }
    setError(null)
    setBusy(true)
    try {
      await register(form.name, form.email, form.password)
      navigate('/', { replace: true })
    } catch (err) {
      setError(err.message)
    } finally {
      setBusy(false)
    }
  }

  return (
    <section className="auth-page">
      <div className="auth-card">
        <h1>Create your account</h1>
        <p className="auth-lede">Save the places you want to go and plan trips in one spot.</p>

        <form className="auth-form" onSubmit={handleSubmit}>
          <label className="auth-field">
            Name
            <input type="text" autoComplete="name" required maxLength={100}
              value={form.name} onChange={update('name')} />
          </label>
          <label className="auth-field">
            Email
            <input type="email" autoComplete="email" required
              value={form.email} onChange={update('email')} />
          </label>
          <label className="auth-field">
            Password
            <input type="password" autoComplete="new-password" required minLength={8} maxLength={72}
              value={form.password} onChange={update('password')} aria-describedby="password-hint" />
            <span className="auth-hint" id="password-hint">At least 8 characters</span>
          </label>
          <label className="auth-field">
            Confirm password
            <input type="password" autoComplete="new-password" required
              value={form.confirm} onChange={update('confirm')} />
          </label>

          {error && <p className="auth-error" role="alert">{error}</p>}

          <button className="auth-submit" type="submit" disabled={busy}>
            {busy ? 'Creating account…' : 'Create account'}
          </button>
        </form>

        <p className="auth-switch">
          Already have an account? <Link to="/login">Log in</Link>
        </p>
      </div>
    </section>
  )
}
