# Student Management System

The Student Management System is a backend REST API application developed using Java and Spring Boot. It provides student record management with CRUD operations, JWT-based authentication, MySQL database integration, and additional features such as search, sorting, and pagination. The application follows a layered architecture with controllers, services, repositories, entities, and DTOs.

## Technologies Used

- **Language:** Java
- **Framework:** Spring Boot
- **Backend:** Spring MVC
- **ORM:** Hibernate
- **Persistence:** Spring Data JPA
- **Database:** MySQL
- **Security:** Spring Security, JWT, BCrypt
- **Build Tool:** Maven
- **Testing:** JUnit 5, Mockito

## Features

- **Student Management:** Create, retrieve, update, and delete student records.
- **JWT Authentication:** Authenticate users and generate JWT tokens.
- **Password Encryption:** Secure password storage using BCrypt.
- **Request Validation:** Validate student input using Jakarta Validation.
- **Search:** Search student records by name.
- **Sorting:** Sort student records based on selected fields.
- **Pagination:** Retrieve student records in paginated results.
- **DTO Pattern:** Use separate request and response DTOs.
- **Exception Handling:** Centralized application exception handling.
- **Database Integration:** Persist student and user information using MySQL and Spring Data JPA.

## Project Structure

```text
src/main/java/com/studentmanagement/studentmanagementsystem/
│
├── config/
│   └── SecurityConfig.java
│
├── controller/
│   ├── AuthController.java
│   └── StudentController.java
│
├── dto/
│   ├── LoginRequest.java
│   ├── StudentRequestDTO.java
│   └── StudentResponseDTO.java
│
├── entity/
│   ├── Student.java
│   └── User.java
│
├── exception/
│   ├── GlobalExceptionHandler.java
│   └── StudentNotFoundException.java
│
├── repository/
│   ├── StudentRepository.java
│   └── UserRepository.java
│
├── security/
│   ├── JwtAuthenticationFilter.java
│   └── JwtService.java
│
└── service/
    ├── CustomUserDetailsService.java
    └── StudentService.java
```

## API Endpoints

All endpoints except `/login` require JWT authentication.

### Authentication

| HTTP Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/login` | Authenticate user and generate JWT token | Public |

### Student Management

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/students` | Add a new student |
| GET | `/students` | Retrieve all students |
| GET | `/students/{id}` | Retrieve a student by ID |
| PUT | `/students/{id}` | Update student details |
| DELETE | `/students/{id}` | Delete a student |
| GET | `/students/search?name={name}` | Search students by name |
| GET | `/students/sort?sort={field}` | Sort student records |
| GET | `/students?page={page}&size={size}&sort={field}&direction={direction}` | Retrieve paginated student records |

### Authentication Workflow

1. Send a POST request to `/login` with valid username and password.
2. The application authenticates the credentials using Spring Security.
3. A JWT token is generated after successful authentication.
4. Include the token in the `Authorization` header when accessing protected endpoints.

Example:

```http
Authorization: Bearer YOUR_JWT_TOKEN
```

## Prerequisites

Before running the application, ensure you have:

- Java installed (compatible with the project configuration).
- MySQL installed and running.
- Maven or the included Maven Wrapper.
- An IDE such as IntelliJ IDEA, Eclipse, or VS Code.

## Database Configuration

### 1. Create a MySQL Database

Create a database in MySQL for the application.

Example:

```sql
CREATE DATABASE student_management;
```

### 2. Configure Application Properties

The repository includes a sample configuration file:

`src/main/resources/application-example.properties`

Copy this file and rename the copy to:

`application.properties`

### 3. Configure Environment Variables

Set the following environment variables on your system:

| Variable | Description |
|---|---|
| `DB_URL` | MySQL database connection URL |
| `DB_USERNAME` | MySQL username |
| `DB_PASSWORD` | MySQL password |
| `JWT_SECRET` | Secret key used for JWT generation |

Example values for a local development environment:

```text
DB_URL=jdbc:mysql://localhost:3306/student_management
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
JWT_SECRET=your_jwt_secret
```

Use your own database credentials and a sufficiently strong JWT secret.

**Note:** The actual `application.properties` file is excluded from Git version control to prevent accidental exposure of sensitive configuration.

## Running the Application

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/student-management-system.git
```

### 2. Navigate to the Project Directory

```bash
cd student-management-system
```

### 3. Configure the Database

Follow the Database Configuration instructions above.

### 4. Run the Application

**Windows:**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux/macOS:**

```bash
./mvnw spring-boot:run
```

The application will start using the configured Spring Boot settings.

## Running Tests

The project includes test classes using JUnit 5 and Mockito.

Run the tests using:

**Windows:**

```powershell
.\mvnw.cmd test
```

**Linux/macOS:**

```bash
./mvnw test
```

## Future Improvements

- Implement role-based authorization.
- Improve API response consistency.
- Extend validation across all endpoints.
- Improve exception handling for unsuccessful update and delete operations.
- Add integration tests for REST API endpoints.
- Develop a frontend application to interact with the backend.

## Author

Developed by - Parthadharya Basa