export function Loading() {
  return <p className="status">Loading…</p>
}

export function ErrorMessage({ error }) {
  const offline = !error.status
  return (
    <p className="status status-error" role="alert">
      {offline
        ? 'Could not reach the server. Check that the Spring Boot backend is running on port 8080.'
        : error.message}
    </p>
  )
}
