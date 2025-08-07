# Load & Booking Management System 🚛

A Spring Boot backend for managing Loads and Bookings for a logistics platform. Built with PostgreSQL, JPA, Swagger, and tested with JUnit & Mockito.

---

## 🔧 Tech Stack

- Java 17
- Spring Boot 3.2.x
- Spring Data JPA
- PostgreSQL
- JUnit + Mockito
- Swagger / OpenAPI
- Lombok

---

## ⚙️ Setup Instructions

1. **Clone this repository:**

   ```bash
   git clone https://github.com/your-username/load-booking-service.git
   cd load-booking-service
   ```

2. **Configure PostgreSQL:**

   Create a database named `load_booking` and update `application.yml`:

   ```yaml
   spring:
     datasource:
       url: jdbc:postgresql://localhost:5432/load_booking
       username: postgres
       password: your_password
   ```

3. **Run the application:**

   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

4. **Test the APIs:**

   Open:  
   👉 [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

---

## 📦 API Overview

### ✅ Load Endpoints

| Method | Endpoint         | Description              |
|--------|------------------|--------------------------|
| POST   | `/load`          | Create new load          |
| GET    | `/load`          | List loads with filters  |
| GET    | `/load/{id}`     | Get load by ID           |
| PUT    | `/load/{id}`     | Update load              |
| DELETE | `/load/{id}`     | Delete load              |

### ✅ Booking Endpoints

| Method | Endpoint            | Description              |
|--------|---------------------|--------------------------|
| POST   | `/booking`          | Create new booking       |
| GET    | `/booking`          | List bookings with filters |
| GET    | `/booking/{id}`     | Get booking by ID        |
| PUT    | `/booking/{id}`     | Update booking           |
| DELETE | `/booking/{id}`     | Delete booking           |

---

## 🧪 Testing

Run tests:

```bash
mvn test
```

Includes unit tests for services using **Mockito** with 60%+ coverage.

---

## ✍️ Author

**Nidhi Patel**  
Email: nidhipatel2332003@gmail.com 
GitHub: [github.com/Nidhi233](https://github.com/Nidhi233)

---