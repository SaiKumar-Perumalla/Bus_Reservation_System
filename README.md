# Bus Reservation System

A bus reservation web application with a Java 17 / Spring Boot backend and HTML pages for searching buses, login, seat selection, payment and admin.

## Overview

The project is split into a Spring Boot REST backend and a set of standalone HTML frontend pages. The backend exposes REST controllers for authentication, buses and bookings, and persists data with Spring Data JPA. The frontend pages call the backend API from the browser.

## Features

- Search buses by source, destination and date from the home page
- Login page for users
- Seat selection page
- Payment page
- Admin page
- REST APIs for authentication, buses and bookings, including creating, listing, updating and deleting bookings

## Tech stack

- Java 17
- Spring Boot 3.2.5
- Spring Web
- Spring Data JPA
- Gradle
- MySQL (configured via environment variables)
- HTML, CSS and JavaScript

## Project structure

```text
Bus_Reservation_System/
├── backend/
│   ├── build.gradle
│   ├── settings.gradle
│   ├── gradlew / gradlew.bat
│   └── src/main/
│       ├── java/com/busbooking/backend/
│       │   ├── controller/   # Auth, Bus and Booking REST controllers
│       │   ├── model/        # Booking, Bus, Payment and User entities
│       │   └── repository/   # Spring Data JPA repositories
│       └── resources/
│           └── application.properties
└── frontend/
    ├── index.html    # Search buses
    ├── login.html
    ├── seats.html    # Seat selection
    ├── payment.html
    └── admin.html
```

## Prerequisites

- Java 17
- MySQL running locally
- A modern web browser

## Configuration

Database credentials are **not** stored in the repository. `backend/src/main/resources/application.properties` reads them from environment variables:

- `DB_URL` — JDBC URL (default: `jdbc:mysql://localhost:3306/bus_booking`)
- `DB_USERNAME` — MySQL username (default: `root`)
- `DB_PASSWORD` — MySQL password (**required, no default**)

Before running the backend, create a MySQL database named `bus_booking` (or point `DB_URL` at your own database) and set the environment variables.

macOS / Linux:

```bash
export DB_URL="jdbc:mysql://localhost:3306/bus_booking"
export DB_USERNAME="your_mysql_username"
export DB_PASSWORD="your_mysql_password"
```

Windows PowerShell:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/bus_booking"
$env:DB_USERNAME = "your_mysql_username"
$env:DB_PASSWORD = "your_mysql_password"
```

Never commit real credentials to GitHub. Local secret files such as `.env` and `application-local.properties` are covered by `.gitignore`.

> **Security note:** an earlier version of this repository contained a hard-coded database password. It has been removed from the current code, but it remains in Git history, so that old MySQL password must be changed/rotated and must not be reused.

Hibernate is configured with `spring.jpa.hibernate.ddl-auto=update`, so tables are created/updated automatically on startup.

## Running the backend

Set the environment variables above first, then:

```bash
cd backend
./gradlew bootRun
```

On Windows, use `gradlew.bat bootRun` instead.

## Running the frontend

Open `frontend/index.html` in a browser, or serve the `frontend` folder with any static file server. The pages get the backend address from `frontend/config.js`, which defaults to `http://localhost:8080` for local development (see Deployment below).

## Future improvements

- Add automated tests for the REST controllers and booking flow
- Add screenshots and a short demo
- Improve validation and error handling in the booking and payment flow
- Add CI to build the backend on every push
## Deployment

The intended free deployment is:

- **Frontend:** the static pages in `frontend/`, hosted on GitHub Pages.
- **Backend:** the Spring Boot app in `backend/`, hosted on Render as a Docker web service (free instance type).
- **Database:** a MySQL-compatible database (for example TiDB Cloud Starter, free tier). Render's own free database is PostgreSQL, which this app does not use, so an external MySQL-compatible database is required.

### Backend on Render

1. In Render, create a new **Web Service** from this GitHub repository.
2. Set **Root Directory** to `backend` and **Dockerfile Path** to `./Dockerfile` (that is, `backend/Dockerfile` in the repository). Runtime/language: **Docker**.
3. Choose the **Free** instance type.
4. Set these environment variables in Render (enter the real values in Render only; never commit them):
   - `DB_URL` - JDBC URL of the MySQL-compatible database, for example `jdbc:mysql://<host>:4000/<database>?sslMode=VERIFY_IDENTITY` (use the exact host, port and parameters your database provider gives you).
   - `DB_USERNAME` - database user.
   - `DB_PASSWORD` - database password.
   - `PORT` is provided by Render automatically; `application.properties` reads it as `server.port=${PORT:8080}`, so do not set it manually.
5. Deploy. On first start against an empty database, Hibernate creates the tables (`ddl-auto=update`) and `DataSeeder` inserts a few demo buses, only when the bus table is empty.

Note: free Render web services sleep after a period of inactivity, so the first request after a pause can take about a minute while the service wakes up.

### Frontend on GitHub Pages

1. After the backend is deployed, edit the single value `API_BASE_URL` in `frontend/config.js`, changing the local default `http://localhost:8080` to the deployed backend URL (for example `https://your-service.onrender.com`, with no trailing slash), and commit that change. Every page loads `config.js`, so this is the only place the backend address is set.
2. In the GitHub repository, enable **Settings > Pages** and publish the frontend. Because the pages live in the `frontend/` folder, either publish from a branch/folder that contains them at the site root, or open the pages under the `frontend/` path of the published site.

### Running locally

Local development is unchanged: start MySQL, set `DB_PASSWORD` (and optionally `DB_URL` / `DB_USERNAME`), run `cd backend && ./gradlew bootRun` (backend on `http://localhost:8080`), then open `frontend/index.html` in a browser. With `frontend/config.js` left at its local default, the pages call the local backend.
### Live deployment

- **Live demo (GitHub Pages):** https://saikumar-perumalla.github.io/Bus_Reservation_System/
- **Backend API (Render, free tier):** https://bus-reservation-backend-64e4.onrender.com - the first request after a pause can take about a minute while the free instance wakes up.
- **Database:** TiDB Cloud Starter (free, MySQL-compatible), database `bus_booking`.
