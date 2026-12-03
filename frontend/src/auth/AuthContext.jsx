import { createContext, useContext, useState } from 'react'
import * as api from '../api/auth.js'

const AuthContext = createContext(null)
const STORAGE_KEY = 'ghumakkad.auth'

function isExpired(token) {
  try {
    const payload = JSON.parse(atob(token.split('.')[1].replace(/-/g, '+').replace(/_/g, '/')))
    return payload.exp * 1000 < Date.now()
  } catch {
    return true
  }
}

function loadSaved() {
  try {
    const saved = JSON.parse(localStorage.getItem(STORAGE_KEY))
    if (saved?.token && !isExpired(saved.token)) return saved
    localStorage.removeItem(STORAGE_KEY)
  } catch {
    // Storage unavailable or corrupted: start logged out.
  }
  return null
}

export function AuthProvider({ children }) {
  const [auth, setAuth] = useState(loadSaved)

  function save(data) {
    try {
      localStorage.setItem(STORAGE_KEY, JSON.stringify(data))
    } catch {
      // Still logged in for this tab even if storage fails.
    }
    setAuth(data)
  }

  const value = {
    user: auth?.user ?? null,
    token: auth?.token ?? null,
    login: async (email, password) => {
      const data = await api.login(email, password);
      save(data);
      return data.user;
    },
    register: async (name, email, password) => save(await api.register(name, email, password)),
    logout: () => {
      try {
        localStorage.removeItem(STORAGE_KEY)
      } catch {
        // ignore
      }
      setAuth(null)
    },
  }

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>
}

export function useAuth() {
  return useContext(AuthContext)
}
