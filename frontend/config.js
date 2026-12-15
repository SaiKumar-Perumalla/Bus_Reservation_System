// Shared frontend API configuration - the only place the backend address is set.
// Local development (localhost or opening the files directly) uses the local
// backend; anywhere else (GitHub Pages) uses the deployed Render backend.
const API_BASE_URL = ["localhost", "127.0.0.1", ""].includes(window.location.hostname)
  ? "http://localhost:8080"
  : "https://bus-reservation-backend-64e4.onrender.com";
