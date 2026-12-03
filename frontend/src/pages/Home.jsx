import { useState } from 'react'
import { Link, useNavigate } from 'react-router'
import { api } from '../api/client.js'
import { useApi } from '../useApi.js'
import StampCard from '../components/StampCard.jsx'
import { Loading, ErrorMessage } from '../components/Status.jsx'
import LoginForm from '../components/LoginForm.jsx' // NEW
import { useAuth } from '../auth/AuthContext.jsx'    // NEW

export default function Home() {
  const navigate = useNavigate()
  const { user } = useAuth() // NEW: who is logged in (null if nobody)
  const [query, setQuery] = useState('')
  const { data, error, loading } = useApi(() => api.getFeaturedDestinations(), [])

  function handleSearch(e) {
    e.preventDefault()
    navigate(`/destinations?q=${encodeURIComponent(query.trim())}`)
  }

  return (
    <>
      {/* NEW: a two-column wrapper. Hero on the left, login card on the right */}
      <div className="home-top">
        <section className="hero">
          <h1>Where to next?</h1>
          <p className="hero-sub">
            Hand-picked places across India, with hotels, cabs and flights arranged by people who have been there.
          </p>
          <form className="search" onSubmit={handleSearch} role="search">
            <label htmlFor="q" className="visually-hidden">Search destinations</label>
            <input
              id="q"
              type="search"
              placeholder="Try Darjeeling, Kerala or Goa"
              value={query}
              onChange={(e) => setQuery(e.target.value)}
            />
            <button type="submit">Search</button>
          </form>
        </section>

        {/* NEW: right column. Login form if logged out, welcome if logged in */}
        <aside className="auth-card home-login">
          {user ? (
            <>
              <h2>Hi, {user.name.split(' ')[0]}</h2>
              <p className="auth-lede">You’re logged in. Pick a place below to start planning.</p>
              <Link className="home-login-link" to="/destinations">Browse all destinations</Link>
            </>
          ) : (
            <>
              <h2>Log in</h2>
              <p className="auth-lede">Save places and plan your trips.</p>
              <LoginForm />
            </>
          )}
        </aside>
      </div>

      <section className="section">
        <div className="section-head">
          <h2>Featured this season</h2>
          <Link to="/destinations">See all destinations</Link>
        </div>
        {loading && <Loading />}
        {error && <ErrorMessage error={error} />}
        {data && (
          <div className="stamp-grid">
            {data.map((d) => <StampCard key={d.id} destination={d} />)}
          </div>
        )}
      </section>
    </>
  )
}