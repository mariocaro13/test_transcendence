*This project has been created as part of the 42 curriculum by mcaro-ro*

# Transcendence — Full‑Stack Dockerized Application

## 📌 Project Overview
Transcendence is a full‑stack web application built as part of the 42 Madrid curriculum.  
The project consists of a **Spring Boot backend**, a **PostgreSQL database**, and a **frontend served through Nginx**, all orchestrated using Docker Compose.

The goal is to provide a fully containerized, reproducible, and production‑ready environment following modern software engineering practices.

---

## 📦 Technologies Used
- Spring Boot 4.1 — REST API, JWT authentication  
- PostgreSQL 16 — relational database  
- Docker & Docker Compose — container orchestration  
- Nginx — static file server for the frontend  
- Java 21 (Temurin) — backend runtime  
- Maven — backend build system  
- JWT (jjwt) — authentication  
- Lombok — boilerplate reduction  

---

## 🧱 Architecture
The application is composed of three isolated services:

```

+-------------------+       +-------------------+       +-------------------+
|     Frontend      | <---> |      Backend      | <---> |     PostgreSQL    |
|   (Nginx + SPA)   |       |  (Spring Boot)    |       |     (Database)    |
+-------------------+       +-------------------+       +-------------------+

```

All services communicate through an internal Docker network (`transcendence_net`).  
Only the **frontend** exposes a port to the host machine.

---

## 🔐 Authentication
The backend uses **JWT (JSON Web Tokens)** for stateless authentication:

- `/api/auth/signup` — public  
- `/api/auth/login` — public  
- All other routes require a valid JWT  
- Unauthorized requests return **401**  
- Forbidden requests return **403**

---

## ⚙️ Environment Variables
All configuration is externalized through `.env` (with `.env.example` provided).

```

	# ==========================================================
	# PostgreSQL Database Configuration
	# - POSTGRES_DB: name of the database to be created
	# - POSTGRES_USER: username for the database
	# - POSTGRES_PASSWORD: password for the database user
	# ==========================================================
	POSTGRES_DB=transcendence
	POSTGRES_USER=postgres
	POSTGRES_PASSWORD=postgres

	# ==========================================================
	# Spring Boot DataSource Configuration
	# - SPRING_DATASOURCE_URL: JDBC URL for the database connection
	# - SPRING_DATASOURCE_USERNAME: database username
	# - SPRING_DATASOURCE_PASSWORD: database password
	# ==========================================================
	SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/transcendence
	SPRING_DATASOURCE_USERNAME=postgres
	SPRING_DATASOURCE_PASSWORD=postgres

```

---

## 🐳 Docker Setup

### 1. Build & Run the Full Stack
```
1. Build and run:
docker compose up --build

2. Stop the Stack:
docker compose down

3. Remove volumes (database reset):
docker compose down -v
```

## 📁 Project Structure

```
.
├── backend/
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
├── frontend/
│   ├── src/
│   ├── public/
│   └── Dockerfile
├── docker-compose.yml
├── .env.example
└── README.md
```

## 🧪 Healthcheck
The backend exposes a simple healthcheck endpoint:

```
GET /health
```

Used to verify that the backend is running correctly.

## 🗄️ Database Persistence
PostgreSQL data is stored in a Docker volume:


## 🚀 Deployment
The entire stack can be deployed on any server with Docker installed:

1. Copy project files

2. Create .env from .env.example with your owns credentials

3. Run docker compose up --build

4. Access the frontend via the server’s IP

## 📜 License
This project is part of the 42 Madrid curriculum.
Usage follows the school’s academic guidelines.
