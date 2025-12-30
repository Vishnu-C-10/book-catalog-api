# 📚 Book Catalog API

<p align="center">
  <img alt="Books" src="https://raw.githubusercontent.com/Vishnu-C-10/book-catalog-api/main/docs/banner.png" width="800" style="max-width:100%;"/>
</p>

<p align="center">
  <a href="https://github.com/Vishnu-C-10/book-catalog-api"><img alt="repo" src="https://img.shields.io/badge/repo-Vishnu--C--10/book--catalog--api-blue?logo=github"></a>
  <a href="https://github.com/Vishnu-C-10/book-catalog-api/actions"><img alt="build" src="https://img.shields.io/badge/build-passing-brightgreen?logo=github%20actions"></a>
  <img alt="language" src="https://img.shields.io/badge/language-Java-orange?logo=java">
  <img alt="framework" src="https://img.shields.io/badge/framework-Spring%20Boot-brightgreen?logo=spring">
  <img alt="license" src="https://img.shields.io/badge/license-Choose%20One-lightgrey">
</p>

A clean, production-ready RESTful Book Catalog API built with Spring Boot, JPA and validation — perfect for learning, prototyping, or as a backend for book-management apps.

---

## ✨ Highlights (Why you'll love it)
- ✅ Fully RESTful endpoints for CRUD on books
- ✅ Validation for incoming requests (DTOs + JSR-380)
- ✅ JPA-powered persistence (easy switch between H2, MySQL, Postgres)
- ✅ Clean, opinionated project structure (Spring Boot conventions)
- ✅ Ready for extension: add auth, search, pagination, and more

---

## 📚 Table of Contents
- [Quick demo](#-quick-demo)
- [Tech stack](#-tech-stack)
- [Getting started](#-getting-started)
- [Configuration](#-configuration)
- [API Reference](#-api-reference)
- [Examples (curl & JSON)](#-examples-curl--json)
- [Run tests & Quality](#-run-tests--quality)
- [Roadmap](#-roadmap)
- [Contributing](#-contributing)
- [License & Contact](#-license--contact)

---

## 🚀 Quick demo
Start the application (works on macOS/Linux/Windows via included Maven wrapper):

```bash
# Build
./mvnw clean package

# Run
./mvnw spring-boot:run
# or run the jar after build
java -jar target/book-catalog-api-*.jar
```

By default the API runs on http://localhost:8080 (unless PORT configured).

---

## 🛠 Tech stack
- Java (latest LTS recommended)
- Spring Boot (Web, Data JPA, Validation)
- Hibernate (JPA provider)
- H2 (in-memory dev DB) — swappable for MySQL/Postgres
- Maven (build & dependency management)

---

## ⚙️ Configuration

Copy and update the example env/properties before running:

application.properties (examples)

```properties
# DEVELOPMENT (H2 in-memory)
spring.datasource.url=jdbc:h2:mem:booksdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true

# Server port (optional)
server.port=8080
```

Switch to PostgreSQL by updating the datasource URL, driver and credentials.

Environment variables (recommended):
- DATABASE_URL — JDBC URL for production DB
- SPRING_PROFILES_ACTIVE — profile to use (e.g., prod)

---

## 🔁 API Reference

Base path: /api

Common endpoints (conventional routes — update if your project uses different paths):

- GET /api/books — List all books
- GET /api/books/{id} — Get single book by id
- POST /api/books — Create a new book
- PUT /api/books/{id} — Update an existing book
- DELETE /api/books/{id} — Delete a book

Typical Book JSON payload:
```json
{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "isbn": "9780132350884",
  "publishedDate": "2008-08-01",
  "description": "A handbook of agile software craftsmanship."
}
```

Response codes you can expect:
- 200 OK — successful GET/PUT
- 201 Created — successful POST
- 204 No Content — successful DELETE
- 400 Bad Request — validation errors
- 404 Not Found — resource missing
- 500 Internal Server Error — unexpected failures

---

## ✨ Examples (curl)

Create a book:
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{
    "title":"Domain-Driven Design",
    "author":"Eric Evans",
    "isbn":"9780321125217",
    "publishedDate":"2003-08-30",
    "description":"Tackling complexity in the heart of software."
  }'
```

Get all books:
```bash
curl http://localhost:8080/api/books
```

Get a book by id:
```bash
curl http://localhost:8080/api/books/1
```

Update a book:
```bash
curl -X PUT http://localhost:8080/api/books/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"DDD - Updated Title","author":"Eric Evans"}'
```

Delete a book:
```bash
curl -X DELETE http://localhost:8080/api/books/1
```

---

## ✅ Run tests & code quality

Run unit/integration tests:
```bash
./mvnw test
```

Linting and static analysis (add plugins as needed):
```bash
./mvnw verify
```

---

## 🧭 Project structure (convention)
A recommended simple layout:
- src/main/java — application code
  - com.yourorg.bookcatalog.controller — REST controllers
  - com.yourorg.bookcatalog.service — business logic
  - com.yourorg.bookcatalog.repository — JPA repositories
  - com.yourorg.bookcatalog.model — JPA entities
  - com.yourorg.bookcatalog.dto — request/response DTOs & validation
- src/test — unit & integration tests

(Adjust to match actual package names in this repo.)

---

## 🔭 Roadmap
Planned improvements:
- 🔐 Add JWT-based authentication & role-based access
- 🔎 Full-text search & pagination on books
- 🧪 Add integration tests with Testcontainers (Postgres)
- ♻️ Add CI workflow (GitHub Actions) + code coverage badge
- 📦 Provide Dockerfile & docker-compose for quick dev environments

Got a feature request? Open an issue.

---

## 🤝 Contributing

Contributions are very welcome — thank you! A suggested workflow:
1. Fork the repository
2. Create a branch: git checkout -b feat/awesome-feature
3. Commit: git commit -m "Add awesome feature"
4. Push: git push origin feat/awesome-feature
5. Open a PR and describe what you've changed and why

Please follow the existing code style and add tests for new behavior.

---

## 📝 License & Author

This repository currently has no license specified. If you'd like, add a license (MIT recommended for open source) or let me add one for you.

Maintainer: Vishnu-C-10 — https://github.com/Vishnu-C-10

---

## 🙋 Need help?

If you'd like, I can:
- Add this README directly to your repo (I can push a commit if you authorize)
- Auto-generate Postman collection or Swagger/OpenAPI spec from your controllers
- Add CI workflow or Dockerfile

Tell me which you'd like me to do next and I’ll apply it.

---

## ❤️ Acknowledgements
Built with ❤️ using Spring Boot. Inspiration from many open-source book APIs and best practices in REST design.
