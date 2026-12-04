import { Navigate, useLocation } from 'react-router'
import { useAuth } from '../auth/AuthContext.jsx'

function RequireAdmin({ children }) {
    const { user } = useAuth()
    const location = useLocation()

    if (!user) {
        return <Navigate to="/login" replace state={{ from: location }} />
    }

    if (user.role !== 'ADMIN') {
        return <p>Admins only</p>
    }

    return children
}

export default RequireAdmin