# Task Manager API

A RESTful Task Management API developed using **Java 21, Spring Boot, Spring Data JPA, and MariaDB**. This project focuses on practical backend development concepts, including CRUD operations, pagination, sorting, searching, validation, and centralized exception handling.

## 🚀 Features

- **Task CRUD:** Create, retrieve, update, and delete tasks.
- **Pagination:** Retrieve tasks in manageable pages.
- **Sorting:** Sort tasks using supported entity fields.
- **Search:** Search tasks by heading.
- **Task Status:** Mark tasks as completed or pending.
- **Request Validation:** Validate incoming request data.
- **Global Exception Handling:** Handle application exceptions centrally.
- **Structured Error Responses:** Return consistent error responses with timestamps.
- **Logging:** Application logging using SLF4J and Lombok.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot | Backend framework |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| MariaDB | Relational database |
| Maven | Build and dependency management |
| Lombok | Boilerplate reduction |
| Jakarta Validation | Request validation |
| SLF4J | Application logging |
| Postman | API testing |

## 📁 Project Structure

```text
src/
└── main/
    ├── java/com/taskmanager/
    │   ├── Modal/
    │   │   └── Task.java
    │   ├── Repository/
    │   │   └── TaskRepository.java
    │   ├── Service/
    │   │   ├── TaskService.java
    │   │   └── impl/
    │   │       └── TaskServiceImpl.java
    │   ├── controller/
    │   │   └── TaskController.java
    │   ├── exception/
    │   │   └── GlobalExceptionHandler.java
    │   ├── utils/
    │   │   └── ApiResponse.java
    │   └── TaskManagmentApplication.java
    └── resources/
        └── application.properties
```

## ⚙️ Getting Started

### Prerequisites

- Java 21
- Maven
- MariaDB
- Git

### 1. Clone the repository

```bash
git clone https://github.com/vaibhav6395/task-manager.git
```

### 2. Navigate to the project

```bash
cd task-manager
```

### 3. Create the database

Open MariaDB and execute:

```sql
CREATE DATABASE taskManager;
```

### 4. Configure database credentials

The project uses the following datasource configuration:

```properties
spring.application.name=Task-Managment

spring.datasource.url=jdbc:mariadb://localhost:3306/taskManager
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.format_sql=true
```

Set your database credentials as environment variables.

**Linux:**

```bash
export DB_USERNAME="your_username"
export DB_PASSWORD="your_password"
```

**Windows PowerShell:**

```powershell
$env:DB_USERNAME="your_username"
$env:DB_PASSWORD="your_password"
```

### 5. Run the application

```bash
mvn spring-boot:run
```

The application will start at:

`http://localhost:8080`

## 🔗 API Endpoints

Base URL: `http://localhost:8080/api`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/create` | Create a task |
| GET | `/{id}` | Retrieve a task by ID |
| GET | `/tasks` | Retrieve tasks with pagination and sorting |
| GET | `/search/{heading}` | Search tasks by heading |
| POST | `/task/update/{id}` | Update an existing task |
| DELETE | `/{id}` | Delete a task |
| PUT | `/done/{id}` | Mark a task as completed |
| PUT | `/undone/{id}` | Mark a task as pending |

### Pagination Example

```http
GET /api/tasks?page=0&size=10&sortBy=id
```

### Search Example

```http
GET /api/search/Java
```

## 🧠 Concepts Practiced

- RESTful API development
- Layered application architecture
- Spring Dependency Injection
- Spring Data JPA
- Entity validation
- Pagination and sorting
- Global exception handling
- HTTP status codes
- Logging and debugging
- MariaDB integration

## 🔮 Future Improvements

- Entity relationships and task categories
- Unit and integration testing
- DTO-based request and response models
- Spring Security and JWT authentication
- Swagger/OpenAPI documentation

## 👨‍💻 Author

**Vaibhav Nath Tiwari**

BCA Cybersecurity Student | Backend Development Enthusiast

- GitHub: [vaibhav6395](https://github.com/vaibhav6395)
- Project Repository: [Task Manager](https://github.com/vaibhav6395/task-manager)

---

*Built as a hands-on project to strengthen practical Java and Spring Boot backend development skills.*
