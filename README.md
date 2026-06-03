# 💪 Motivational Message System — Spring Boot
### Full-Stack Web Application | Spring Boot + Spring Security + In-Memory Auth + Vanilla JS

> **Built by [Sakshi Tokekar](https://github.com/sakshitokekar)**

---

## 🚀 What This Project Demonstrates

A secured motivational message app that introduces key Spring Security concepts — authentication, role-based access, session management — while also demonstrating **thread-safe file I/O** for persistent API hit tracking. No database required, yet the architecture is clean and production-aware.

- ✅ **Spring Security with in-memory users** — demonstrates `InMemoryUserDetailsManager` with `USER` and `ADMIN` roles, a common pattern in enterprise apps for fixed service accounts
- ✅ **Role-based endpoint protection** — `/stats` is ADMIN-only; `/gm` requires any authenticated user; `/ab` is public — real-world layered access control
- ✅ **Thread-safe API hit counter** — `StatsService` uses `synchronized` keyword to safely increment a file-based counter across concurrent requests, demonstrating awareness of concurrency issues
- ✅ **Persistent stats without a database** — file I/O (`FileWriter`, `BufferedReader`) to persist the hit count across server restarts
- ✅ **Dynamic UI based on role** — Admin sees the "Show Stats" button; regular users do not — frontend adapts based on the authenticated role
- ✅ **Session-based auth with CORS** — cookie sessions correctly handled between Spring Boot (port 8080) and Python HTTP server (port 5600)
- ✅ **Clean layered architecture** — Controller → Service separation, with a dedicated `StatsService` bean

---

## 🛠️ Tech Stack

| Layer        | Technology                               |
|--------------|------------------------------------------|
| Frontend     | HTML5, CSS3, JavaScript (Fetch API)      |
| Backend      | Java 17, Spring Boot 4.x                 |
| Security     | Spring Security, In-Memory Auth          |
| Stats        | File I/O (synchronized, thread-safe)     |
| Build        | Maven                                    |
| Deployment   | Docker, Environment Variables            |

---

## 📁 Project Structure

```
motivational-message-system-springboot/
├── client/
│   ├── index.html       # Login page
│   ├── home.html        # Home — get message, logout, stats (admin only)
│   └── mystyle.css
├── server/
│   ├── src/main/java/com/sakshitokekar/MotivationalMessage/
│   │   ├── MotivationalMessageApplication.java   # Entry point
│   │   ├── MotivationalMessageController.java    # /ab and /gm endpoints
│   │   ├── MotivationalMessageService.java       # Message logic + stats tracking
│   │   ├── StatsService.java                     # Thread-safe file-based hit counter
│   │   ├── AuthController.java                   # /check and /stats endpoints
│   │   ├── MyUserDetailsService.java             # In-memory USER + ADMIN setup
│   │   ├── SecurityConfig.java                   # Security rules + login/logout
│   │   └── CorsConfig.java                       # CORS for session cookies
│   ├── src/main/resources/
│   │   └── application.properties
│   └── Dockerfile
├── .env
├── .env.example
└── .gitignore
```

---

## ⚙️ How to Run Locally

### 1. Run the Backend (Spring Boot)
```bash
cd server
mvn spring-boot:run
```
Server starts at `http://localhost:8080`

### 2. Run the Frontend (Python HTTP Server)
```bash
cd client
python -m http.server 5600
```
Open `http://localhost:5600/index.html`

### Default Login Credentials
| Username | Password | Role  |
|----------|----------|-------|
| user     | 123      | USER  |
| admin    | 456      | ADMIN |

> Admin users see the **Show Stats** button which displays total API hits. Regular users do not see this option.

---

## 🐳 Run with Docker

```bash
cd server
docker build -t motivational-message-system-springboot .
docker run -p 8080:8080 motivational-message-system-springboot
```

---

## 🔌 REST API Endpoints

| Method | Endpoint  | Access         | Description                        |
|--------|-----------|----------------|------------------------------------|
| GET    | `/ab`     | Public         | About — returns app info           |
| POST   | `/login`  | Public         | Login with form credentials        |
| GET    | `/logout` | Authenticated  | Logout + invalidate session        |
| GET    | `/check`  | Authenticated  | Returns `username,ROLE_xxx`        |
| GET    | `/gm`     | Authenticated  | Get a random motivational message  |
| GET    | `/stats`  | ADMIN only     | Returns total API hit count        |

---

## 💡 Key Learning Outcomes

- Configured **in-memory authentication** with `InMemoryUserDetailsManager` — understanding the alternative to DB-backed auth
- Used **`{noop}` password encoding** — aware of encoding strategies and when to use them
- Built a **thread-safe counter** using `synchronized` — understanding concurrency in a multi-user server environment
- Implemented **file-based persistence** — data survives server restarts without a database
- Applied **role-based UI rendering** — frontend dynamically hides admin features from regular users
- Configured **CORS with credentials** — enabling session cookies to work across different ports
- Structured the app with a **dedicated service layer** — `StatsService` is injected into both `MotivationalMessageService` and `AuthController`, showing proper Spring DI

---

## 👩‍💻 About

**Sakshi Tokekar** — Java Backend Developer  
Passionate about building secure, scalable backend systems and understanding technology from the ground up.

---

*This project is part of my hands-on Spring Boot + Spring Security learning journey.*
