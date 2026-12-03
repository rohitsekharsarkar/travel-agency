// Address of the Spring Boot backend.
const BASE = 'http://localhost:8080'

async function post(path, body) {
  let res
  try {
    res = await fetch(`${BASE}${path}`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(body),
    })
  } catch {
    throw new Error('Can’t reach the server. Check that the backend is running.')
  }
  if (!res.ok) throw new Error(messageFor(res.status, path))
  return res.json()
}

function messageFor(status, path) {
  if (status === 401) return 'That email and password don’t match. Check them and try again.'
  if (status === 409) return 'An account with this email already exists. Log in instead.'
  if (status === 400) {
    return path.endsWith('/register')
      ? 'Check your details. The password needs at least 8 characters.'
      : 'Enter a valid email address and your password.'
  }
  return 'The server ran into a problem. Try again in a moment.'
}

export const login = (email, password) => post('/api/auth/login', { email, password })

export const register = (name, email, password) =>
  post('/api/auth/register', { name, email, password })

// Use this for any request that needs the logged-in user.
export function authHeader(token) {
  return token ? { Authorization: `Bearer ${token}` } : {}
}
