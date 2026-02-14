# Employee Master – Spring Boot CRUD Application

## 📌 Project Description

Employee Master is a simple CRUD (Create, Read, Update, Delete) REST API built using:

- Spring Boot
- Spring Web
- Spring Data JPA
- H2 In-Memory Database
- Lombok

This project demonstrates basic RESTful API development with database integration using JPA.

---

## 🛠 Technologies Used

- Java 17+ (recommended)
- Spring Boot
- Spring Data JPA
- H2 Database
- Maven
- Lombok

---

## 📁 Project Structure

```
com.example.employee_master
 ├── controller
 │     └── EmployeeController.java
 ├── service
 │     └── EmployeeService.java
 ├── repository
 │     └── EmployeeRepository.java
 ├── model
 │     └── Employee.java
 └── EmployeeMasterApplication.java
```

---

## ⚙️ Setup Instructions

### 1️⃣ Clone the Repository

```bash
git clone <your-repository-url>
cd employee-master
```

Or download the ZIP and extract it.

---

### 2️⃣ Open in IDE

Open the project in:

- IntelliJ IDEA
- Eclipse
- VS Code

Make sure Maven dependencies are downloaded.

---

### 3️⃣ Verify `application.properties`

Ensure this configuration exists inside:

```
src/main/resources/application.properties
```

Add:

```properties
# H2 Database
spring.datasource.url=jdbc:h2:mem:employeedb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=<your user name>
spring.datasource.password=<your password>

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# JPA
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 4️⃣ Run the Application

Run the main class in IDE:

```
EmployeeMasterApplication.java
```

Or using Maven (Install Maven if not installed):

```bash
mvn spring-boot:run
```

Application will start at:

```
http://localhost:8080
```

---

## 🗄 Access H2 Database Console

Open browser:

```
http://localhost:8080/h2-console
```

Use:

```
JDBC URL: jdbc:h2:mem:employeedb
Username: <your user name>
Password: <your password>
```

Click **Connect**.

---

## 📡 API Endpoints

Base URL:

```
http://localhost:8080/employees
```

---

### 🔹 1. Create Employee

**POST** `/employees`

```json
{
  "name": "John",
  "email": "john@example.com",
  "department": "IT"
}
```

---

### 🔹 2. Get All Employees

**GET** `/employees`

---

### 🔹 3. Get Employee By ID

**GET** `/employees/{id}`

Example:

```
GET /employees/1
```

---

### 🔹 4. Update Employee

**PUT** `/employees/{id}`

```json
{
  "name": "John Updated",
  "email": "john.updated@example.com",
  "department": "HR"
}
```

---

### 🔹 5. Delete Employee

**DELETE** `/employees/{id}`

---

## 🧪 Testing Tools

You can test APIs using:

- Postman
- Bruno
- curl
- IntelliJ HTTP Client
- Browser (for GET requests)

---

## 🔄 Future Improvements (Optional)

- Add DTO layer
- Add Validation (`@Valid`)
- Add Global Exception Handling
- Add Swagger / OpenAPI
- Connect to MySQL or PostgreSQL
- Add Pagination and Sorting

---

## 📌 Notes

- H2 database is in-memory.
- Data will be lost when the application stops.
- For persistent storage, configure MySQL or PostgreSQL.

---

## 👨‍💻 Author

Developed as a Spring Boot CRUD learning project.