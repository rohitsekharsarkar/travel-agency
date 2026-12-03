import { useState } from 'react'
import { useSearchParams } from 'react-router'
import { api } from '../api/client.js'
import { useApi } from '../useApi.js'
import StampCard from '../components/StampCard.jsx'
import { Loading, ErrorMessage } from '../components/Status.jsx'

export default function Destinations() {
  const [params, setParams] = useSearchParams()
  const q = params.get('q') || ''
  const page = Number(params.get('page') || 0)
  const [input, setInput] = useState(q)
  const { data, error, loading } = useApi(() => api.searchDestinations({ q, page }), [q, page])

  function handleSubmit(e) {
    e.preventDefault()
    setParams(input.trim() ? { q: input.trim() } : {})
  }

  function goTo(p) {
    setParams({ ...(q && { q }), page: String(p) })
  }

  return (
    <section className="section">
      <h1 className="page-title">Destinations</h1>
      <form className="search search-inline" onSubmit={handleSubmit} role="search">
        <label htmlFor="dq" className="visually-hidden">Search destinations</label>
        <input id="dq" type="search" placeholder="Search by place or state" value={input} onChange={(e) => setInput(e.target.value)} />
        <button type="submit">Search</button>
      </form>

      {loading && <Loading />}
      {error && <ErrorMessage error={error} />}
      {data && data.content.length === 0 && (
        <p className="status">No destinations match “{q}”. Try a state name, like Kerala.</p>
      )}
      {data && data.content.length > 0 && (
        <>
          <div className="stamp-grid">
            {data.content.map((d) => <StampCard key={d.id} destination={d} />)}
          </div>
          {data.totalPages > 1 && (
            <nav className="pager" aria-label="Pages">
              <button disabled={page === 0} onClick={() => goTo(page - 1)}>Previous</button>
              <span>Page {page + 1} of {data.totalPages}</span>
              <button disabled={page + 1 >= data.totalPages} onClick={() => goTo(page + 1)}>Next</button>
            </nav>
          )}
        </>
      )}
    </section>
  )
}
