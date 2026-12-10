# 🎓 Student Management System

🔗 **Project Repository:** [https://github.com/Sanjaykumars1722/Student-Management-System](https://github.com/Sanjaykumars1722/Student-Management-System)  
🌐 **Local App URL (after starting the server):** `http://localhost:8080`

A full-stack Student Management System built with:
- **Java (Spring Boot)** — backend logic, REST/MVC controllers
- **MySQL** — database storage
- **HTML + Thymeleaf** — server-rendered pages
- **CSS** — styling

## ✨ Features

- View all students in a table
- Add a new student
- Edit an existing student
- Delete a student
- View full details of a student
- Search students by name, roll number, or department
- Form validation (required fields, email format, phone number format, date of birth)

## 📁 Project Structure

```
student-management-system/
├── pom.xml
├── database.sql                       # Optional manual DB setup script
└── src/main/
    ├── java/com/sms/
    │   ├── StudentManagementSystemApplication.java
    │   ├── model/Student.java
    │   ├── repository/StudentRepository.java
    │   ├── service/StudentService.java
    │   └── controller/
    │       ├── StudentController.java
    │       ├── HomeController.java
    │       └── GlobalExceptionHandler.java
    └── resources/
        ├── application.properties
        ├── templates/
        │   ├── index.html
        │   ├── student-form.html
        │   ├── student-details.html
        │   └── error-page.html
        └── static/css/style.css
```

## 🛠️ Prerequisites

1. **Java 17+** installed (`java -version`)
2. **Maven 3.6+** installed (`mvn -version`)
3. **MySQL Server** running locally (e.g., MySQL 8.x)

## ⚙️ Setup Instructions

### 1. Configure the database connection

Open `src/main/resources/application.properties` and update the username/password
to match your local MySQL setup:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=root
```

> The app uses `createDatabaseIfNotExist=true` and `spring.jpa.hibernate.ddl-auto=update`,
> so **the database and `students` table will be created automatically** the first
> time you run the app — you don't strictly need to run `database.sql` manually.
>
> If you'd prefer to set it up manually (and optionally load sample data), run the
> provided `database.sql` script in MySQL Workbench or the `mysql` CLI:
> ```bash
> mysql -u root -p < database.sql
> ```

### 2. Build the project

```bash
cd student-management-system
mvn clean install
```

### 3. Run the application

```bash
mvn spring-boot:run
```

Or run the generated jar:

```bash
java -jar target/student-management-system-1.0.0.jar
```

### 4. Open in your browser

```
http://localhost:8080
```

This redirects to `http://localhost:8080/students`, where you can manage students.

## 🔍 How It Works

- **`Student.java`** — JPA entity mapped to the `students` table (roll number, name,
  email, phone, department, date of birth, gender, address).
- **`StudentRepository.java`** — Spring Data JPA repository with built-in CRUD methods
  plus a custom search query.
- **`StudentService.java`** — business logic layer (validation helpers, search, CRUD).
- **`StudentController.java`** — handles HTTP routes (`/students`, `/students/new`,
  `/students/edit/{id}`, `/students/save`, `/students/delete/{id}`, `/students/view/{id}`)
  and renders Thymeleaf templates.
- **Templates (`/templates/*.html`)** — HTML pages styled with `style.css`, using
  Thymeleaf to bind to the `Student` model and display dynamic data.

## 🚀 Possible Extensions

- Add authentication/login (Spring Security)
- Add course/subject management and link students to courses
- Add pagination for large student lists
- Export student list to PDF/Excel
- Add a REST API (`@RestController`) for mobile/frontend apps (React/Angular)

## 🐛 Troubleshooting

- **"Access denied for user 'root'@'localhost'"** — update the username/password in
  `application.properties` to match your MySQL credentials.
- **"Unknown database 'student_db'"** — make sure `createDatabaseIfNotExist=true`
  is present in the datasource URL, or run `database.sql` manually first.
- **Port 8080 already in use** — change `server.port` in `application.properties`.
