import { Link, NavLink } from 'react-router'
import AuthNav from './AuthNav.jsx'

export default function Header() {
  return (
    <header className="site-header">
      <Link to="/" className="brand">Ghumakkad</Link>
      <nav aria-label="Main">
        <NavLink to="/destinations">Destinations</NavLink>
        <AuthNav />
      </nav>
    </header>
  )
}