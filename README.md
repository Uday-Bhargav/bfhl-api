# BFHL API — Acropolis Campus Hiring (May 2026)

Spring Boot REST API for Bajaj Finserv Health campus hiring challenge.

## Tech Stack
- **Java 17** + **Spring Boot 3.2.5**
- Maven build
- Docker deployment

## Endpoints

| Method | Route     | Description                          |
|--------|-----------|--------------------------------------|
| POST   | `/bfhl`   | Classifies input data array          |
| GET    | `/health` | Health check (returns `200 OK`)      |

## Run Locally

```bash
# Build and run
mvn clean package
java -jar target/bfhl-api-1.0.0.jar

# Or with Maven
mvn spring-boot:run
```

The API starts on port **8080** by default.

## Test

```bash
mvn test
```

## Docker

```bash
docker build -t bfhl-api .
docker run -p 8080:8080 bfhl-api
```

## Deploy to Render

1. Push this repo to GitHub
2. Go to [render.com](https://render.com) → New + → Web Service → Deploy from GitHub
3. Select **Docker** as runtime, **Free** instance type
4. Render auto-detects the Dockerfile and deploys

## Example Request

```bash
curl -X POST https://bfhl-api-a1h7.onrender.com/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["a", "1", "334", "4", "R", "$"]}'
```

## Author
- **Uday Bhargav**
- Email: udaybhargav230978@acropolis.in
- Roll no.: 0827CD231073
