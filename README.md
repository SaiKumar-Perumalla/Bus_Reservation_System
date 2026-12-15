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

Open `frontend/index.html` in a browser, or serve the `frontend` folder with any static file server. The pages expect the backend API to be available locally.

## Future improvements

- Add automated tests for the REST controllers and booking flow
- Add screenshots and a short demo
- Improve validation and error handling in the booking and payment flow
- Add CI to build the backend on every push
