# Blog

A full-stack blog application with a Spring Boot REST API backend and a React + TypeScript frontend. Supports user authentication, post creation/editing with draft and published states, categories, and tags.

## Tech Stack

**Backend**
- Java 25 / Spring Boot
- Spring Web MVC
- Spring Data JPA (Hibernate)
- Spring Security with JWT authentication (jjwt)
- PostgreSQL (H2 available for local/dev use)
- Lombok
- Maven

**Frontend**
- React 18 + TypeScript
- Vite
- Tailwind CSS
- NextUI
- Tiptap (rich text editor)
- Axios
- React Router

> **Note:** The frontend was built by following a Devtirotutorial and is not original work. The backend was built by me.

## Features

- JWT-based authentication (login)
- Create, update, delete, and view blog posts
- Draft and published post statuses
- Categories and tags for organizing posts
- Rich text editing for post content

## API Overview

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/auth/login` | Authenticate a user and receive a JWT |
| GET | `/api/v1/posts` | List posts |
| GET | `/api/v1/posts/drafts` | List draft posts |
| GET | `/api/v1/posts/{id}` | Get a single post |
| POST | `/api/v1/posts` | Create a post |
| PUT | `/api/v1/posts/{id}` | Update a post |
| DELETE | `/api/v1/posts/{id}` | Delete a post |
| GET | `/api/v1/categories` | List categories |
| POST | `/api/v1/categories` | Create a category |
| DELETE | `/api/v1/categories/{id}` | Delete a category |
| GET | `/api/v1/tags` | List tags |
| POST | `/api/v1/tags` | Create tags |
| DELETE | `/api/v1/tags/{id}` | Delete a tag |

## Getting Started

### Prerequisites

- Java 25+
- Maven (or use the included `mvnw` wrapper)
- Node.js + npm
- Docker (for running PostgreSQL locally)

### Backend Setup

1. Start the database (PostgreSQL + Adminer) from the `backend` directory:
   ```bash
   cd backend
   docker compose up -d
   ```
2. Configure `src/main/resources/application.properties` with your own database credentials and JWT secret (do not commit real secrets).
3. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
   The API will start on `http://localhost:8081`.

Adminer (DB admin UI) will be available at `http://localhost:8888`.

### Frontend Setup

1. Install dependencies:
   ```bash
   cd frontend
   npm install
   ```
2. Start the dev server:
   ```bash
   npm run dev
   ```

## Project Structure

```
Blog/
├── backend/    # Spring Boot REST API
└── frontend/   # React + TypeScript client
```

## Credits

- Frontend built by following a tutorial from Devtiro.
- Backend implemented independently.

## License

This project is for learning/portfolio purposes.
