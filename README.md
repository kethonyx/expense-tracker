# Expense Tracker

Expense Tracker is a full-stack budgeting dashboard for logging income and expenses, organizing transactions by category, and reviewing a quick monthly summary.

## Features

- Add income and expense transactions
- Categorize spending
- Review monthly income, expenses, and balance
- Filter the transaction feed by type
- Delete transactions with immediate UI refresh
- Clean dashboard-focused interface

## Stack

- Backend: Java 21, Spring Boot, Spring Data JPA, Flyway, PostgreSQL
- Frontend: React, TypeScript, Vite, Axios

## Local Setup

### Backend

Start PostgreSQL:

```bash
docker compose up -d postgres
```

Then run:

```bash
mvn spring-boot:run
```

Backend runs on `http://localhost:8081`.

By default the backend connects to:

```text
jdbc:postgresql://localhost:5434/expense_tracker
```

You can override the connection with `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`.

### Frontend

From `expense-tracker-frontend/`:

```bash
npm install
npm run dev
```

Frontend runs on `http://localhost:5173`.

If needed, set:

```bash
VITE_API_URL=http://localhost:8081/api
```

## API

- `GET /api/categories`
- `GET /api/transactions`
- `POST /api/transactions`
- `DELETE /api/transactions/{id}`
- `GET /api/summary/current-month`
