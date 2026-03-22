# TaksingIntern - Mini Compliance Tracker

A complete full-stack assignment project built with **Spring Boot** and **React**.

## Features

- View all clients
- Select a client and view its compliance tasks
- Add a new compliance task
- Update task status
- Filter by status and category
- Search tasks
- Sort tasks
- Summary stats
- Highlight overdue pending/in-progress tasks
- Persistent storage using H2 file database
- Seed data included
- Docker support included
- No Lombok used

## Tech Stack

### Backend
- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- H2 Database
- Bean Validation

### Frontend
- React 18
- Vite
- Plain CSS

## Project Structure

- `backend` - Spring Boot API
- `frontend` - React app

## Backend API

- `GET /api/clients`
- `GET /api/clients/{clientId}/tasks`
- `POST /api/clients/{clientId}/tasks`
- `PATCH /api/tasks/{taskId}/status`

## How to Run Locally

### 1) Backend

Open `taksingintern/backend` in IntelliJ.

Use Java 17.

Run:

```bash
mvn spring-boot:run
```

Backend runs on:

```text
http://localhost:8080
```

H2 console:

```text
http://localhost:8080/h2-console
```

JDBC URL:

```text
jdbc:h2:file:./data/taksinginterndb
```

### 2) Frontend

Open `taksingintern` root in VS Code.

Run:

```bash
cd frontend
npm install
npm run dev
```

Frontend runs on:

```text
http://localhost:5173
```

## Docker Run

```bash
docker compose up --build
```

## Deployment Suggestion

- Push code to GitHub with commit history
- Deploy backend on Render or Railway
- Deploy frontend on Vercel or Netlify
- Set frontend environment variable:

```text
VITE_API_BASE_URL=https://your-backend-url/api
```

- Set backend CORS property if needed:

```text
APP_CORS_ALLOWED_ORIGIN=https://your-frontend-url
```

## Assumptions

- Status options: `PENDING`, `IN_PROGRESS`, `COMPLETED`
- Priority options: `LOW`, `MEDIUM`, `HIGH`
- Overdue means due date is before today and task is not completed

## Tradeoffs

- H2 file database was chosen for quick setup and persistence without external DB setup
- Authentication is intentionally omitted because the assignment focuses on core task tracking workflow
- UI is kept simple and functional over design complexity

## Submission Checklist

- Deployed frontend link
- Live backend link
- GitHub repository link with commit history
- README with setup instructions
- Short tradeoffs/assumptions note
