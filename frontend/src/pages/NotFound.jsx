import { Link } from 'react-router'

export default function NotFound() {
  return (
    <section className="section">
      <h1 className="page-title">This page doesn't exist</h1>
      <p className="status">The link may be old or mistyped. <Link to="/destinations">Browse all destinations</Link> instead.</p>
    </section>
  )
}
