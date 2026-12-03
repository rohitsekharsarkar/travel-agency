import react from '@vitejs/plugin-react'
import { defineConfig } from 'vite'

export default defineConfig({
  plugins: [react()],
  server: {
    port: 5173,
    // In development, forward /api calls to Spring Boot so you don't fight CORS locally.
    proxy: {
      '/api': 'http://localhost:8080',
    },
  },
})
