import { Link, useParams } from 'react-router'
import { api } from '../api/client.js'
import { useApi } from '../useApi.js'
import { Loading, ErrorMessage } from '../components/Status.jsx'
import NotFound from './NotFound.jsx'

export default function DestinationDetail() {
  const { slug } = useParams()
  const { data, error, loading } = useApi(() => api.getDestination(slug), [slug])

  if (loading) return <section className="section"><Loading /></section>
  if (error?.status === 404) return <NotFound />
  if (error) return <section className="section"><ErrorMessage error={error} /></section>

  return (
    <article className="section detail">
      <Link to="/destinations" className="back">All destinations</Link>
      <h1 className="page-title">{data.name}</h1>
      <p className="detail-meta">{data.region}, {data.country}</p>
      {data.bestTimeToVisit && (
        <p className="detail-season"><strong>Best time to visit:</strong> {data.bestTimeToVisit}</p>
      )}
      <p className="detail-lead">{data.shortDescription}</p>
      {data.description && <p className="detail-body">{data.description}</p>}
    </article>
  )
}
