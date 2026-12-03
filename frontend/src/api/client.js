// Single place for all backend calls. Add hotels, cabs, bookings here later.
const BASE_URL = import.meta.env.VITE_API_BASE_URL || ''

async function request(path, options = {}) {
  const res = await fetch(`${BASE_URL}${path}`, {
    headers: { 'Content-Type': 'application/json', ...options.headers },
    ...options,
  })
  if (!res.ok) {
    const body = await res.json().catch(() => ({}))
    const error = new Error(body.message || `Request failed with status ${res.status}`)
    error.status = res.status
    throw error
  }
  return res.status === 204 ? null : res.json()
}

export const api = {
  getFeaturedDestinations: () => request('/api/v1/destinations/featured'),
  searchDestinations: ({ q = '', page = 0, size = 12 } = {}) =>
    request(`/api/v1/destinations?q=${encodeURIComponent(q)}&page=${page}&size=${size}`),
  getDestination: (slug) => request(`/api/v1/destinations/${encodeURIComponent(slug)}`),
}
