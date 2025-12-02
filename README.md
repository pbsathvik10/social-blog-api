# Spring Social Media Blog API (Minimal)

This is a minimal Spring Boot backend-only social media blog API.
Features:
- User registration / login (basic)
- CRUD for Messages (create, read, update, delete)
- Spring Data JPA with MySQL (sample configuration)
- Basic Spring Security configuration (in-memory for demo)

### How to run
1. Update `src/main/resources/application.properties` with your MySQL credentials
2. Build: `mvn clean package`
3. Run: `mvn spring-boot:run` or `java -jar target/social-blog-0.0.1-SNAPSHOT.jar`

### Endpoints (examples)
- `POST /api/auth/register` - create a new user
- `POST /api/auth/login` - login (demo, returns 200 on success)
- `GET /api/messages` - list messages
- `GET /api/messages/{id}` - get message by id
- `POST /api/messages` - create message
- `PUT /api/messages/{id}` - update message
- `DELETE /api/messages/{id}` - delete message

This project is intentionally minimal and educational. Extend with DTOs, tests, and real authentication as needed.
