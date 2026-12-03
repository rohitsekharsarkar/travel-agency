# Ghumakkad Travels

Travel agency website. React (Vite) frontend + Spring Boot 3 / Java 21 backend + MySQL.

```
travel-agency/
├── backend/    Spring Boot API  → http://localhost:8080
└── frontend/   React app        → http://localhost:5173
```

## 1. One-time Mac setup

```bash
# Homebrew (package manager for macOS)
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
# On Apple Silicon, follow the two "Next steps" lines Homebrew prints to add it to your PATH.

brew install --cask temurin@21   # Java 21
brew install maven node mysql git
brew services start mysql        # runs MySQL in the background, also after restart

java -version && mvn -v && node -v && mysql --version
```

Secure MySQL (optional locally, recommended):

```bash
mysql_secure_installation
```

If you set a root password, export it before starting the backend:

```bash
export DB_PASSWORD='your-password'
```

Editors: IntelliJ IDEA Community (backend) and VS Code (frontend). Postman or Bruno for testing the API.

## 2. Run the backend

```bash
cd backend
mvn spring-boot:run
```

On first start, Flyway creates the `travel_agency` database tables and inserts 8 sample destinations.

Check it: http://localhost:8080/api/v1/destinations/featured and http://localhost:8080/actuator/health

## 3. Run the frontend (new terminal tab)

```bash
cd frontend
npm install
npm run dev
```

Open http://localhost:5173. In development, Vite forwards `/api` calls to port 8080.

## API (v1)

| Method | Path | Notes |
|---|---|---|
| GET | /api/v1/destinations?q=&page=&size= | Search + paging |
| GET | /api/v1/destinations/featured | Home page list |
| GET | /api/v1/destinations/{slug} | Detail |
| POST | /api/v1/destinations | Create (admin-only in Phase 2) |
| PUT | /api/v1/destinations/{id} | Update |
| DELETE | /api/v1/destinations/{id} | Delete |

Example create:

```bash
curl -X POST localhost:8080/api/v1/destinations -H 'Content-Type: application/json' -d '{
  "name": "Coorg", "region": "Karnataka",
  "shortDescription": "Coffee estates, waterfalls and misty hills.",
  "bestTimeToVisit": "October to March", "featured": false }'
```

## Database changes

Never edit an existing migration. Add a new file: `V3__create_hotels.sql`, `V4__...`, and so on.

## Roadmap

1. Destinations (this) ✅
2. Users + Spring Security/JWT, admin role
3. Hotels and rooms linked to destinations
4. Bookings (Booking + BookingItem) and Razorpay payments
5. Cabs, then flights via a supplier API
6. Deploy on AWS (EC2 + RDS + S3/CloudFront)
