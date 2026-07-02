# Capstone Project - Academic Assessment System 🎓

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.4-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)
[![Thymeleaf](https://img.shields.io/badge/Thymeleaf-Template-green.svg)](https://www.thymeleaf.org/)

> A comprehensive, full-stack Spring Boot web application designed for academic institutions to streamline and manage capstone projects, assessments, rubrics, and deadlines.

This repository serves as my Capstone Project showcasing my backend and full-stack development skills using modern Java technologies. It is built with a robust role-based architecture to cater to different academic stakeholders.

---

## ✨ Features

- **Role-Based Access Control (RBAC):** Secure authentication and authorization for Admins, Lecturers, Students, and Industrial Supervisors using Spring Security.
- **Rubric & Criteria Management:** Dynamic creation and allocation of assessment rubrics and grading criteria.
- **Group Management:** Organizes students into project groups for streamlined team evaluations.
- **Deadline Tracking:** System to manage project deliverables and submission deadlines.
- **Email Integration:** Automated password resets and notifications via Spring Mail.

## 🛠️ Technologies & Tools

- **Backend:** Java 17, Spring Boot 3.x, Spring MVC, Spring Data JPA, Spring Security
- **Frontend:** Thymeleaf, HTML5, CSS3, Vanilla JavaScript
- **Database:** MySQL
- **Build Tool:** Maven
- **Other:** Lombok, Spring Boot Actuator, Spring Boot DevTools

---

## 🚀 Getting Started

Follow these steps to set up the project locally on your machine.

### Prerequisites

Ensure you have the following installed:
- [Java Development Kit (JDK) 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
- [Maven](https://maven.apache.org/install.html) (Optional, as the project includes Maven Wrapper `mvnw`)
- [MySQL Server](https://dev.mysql.com/downloads/mysql/)

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/your-repo-name.git
cd your-repo-name/adproject
```

### 2. Database Configuration

1. Log into your MySQL instance and create a new database:
   ```sql
   CREATE DATABASE aas_db;
   ```
2. Navigate to `src/main/resources/application.properties` and update your database credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/aas_db?useSSL=false&allowPublicKeyRetrieval=true
   spring.datasource.username=YOUR_MYSQL_USERNAME
   spring.datasource.password=YOUR_MYSQL_PASSWORD
   ```
3. *Note:* The application uses `spring.jpa.hibernate.ddl-auto=update`, which will automatically generate the required tables upon startup. 
4. (Optional) Run the provided `SQLQuery1.sql` script found in the root directory to populate the database with initial sample users (e.g., `admin1`, `student1`).

### 3. Email Configuration (Optional)

If you wish to test the "Forgot Password" feature, configure your SMTP server settings in `application.properties`:
```properties
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
```

### 4. Running the Application

You can run the application directly using the Maven Wrapper from the `adproject` directory:

**On Windows:**
```cmd
mvnw.cmd spring-boot:run
```

**On Mac/Linux:**
```bash
./mvnw spring-boot:run
```

Alternatively, open the project in your favorite IDE (IntelliJ IDEA, Eclipse, or VS Code) and run the `AdprojectApplication.java` main class.

### 5. Accessing the Application

Once the server starts, open your web browser and navigate to:
👉 **[http://localhost:8080/](http://localhost:8080/)**

Log in using the credentials defined in your database or inserted via the SQL script.

---

## 📂 Project Structure

```
adproject/
├── src/main/java/com/capstone/adproject/
│   ├── config/       # Security and Thymeleaf configurations
│   ├── controller/   # Spring MVC Controllers (Admin, Auth, Student, etc.)
│   ├── model/        # JPA Entities (Admin, Student, Rubric, Assessment, etc.)
│   ├── repositories/ # Spring Data JPA Repositories
│   └── service/      # Business logic and service layer
├── src/main/resources/
│   ├── static/       # CSS, Images, JS assets
│   ├── templates/    # Thymeleaf HTML views
│   └── application.properties # Application configurations
└── pom.xml           # Maven dependencies
```

---

## 🤝 Contact

Thank you for checking out my project! If you're a recruiter or fellow developer with questions or feedback, feel free to reach out.

- 💼 **LinkedIn:** [LinkedIn Profile](https://www.linkedin.com/in/danial-ihsan-mohd-nadhir-66635b3a8/)
- 🐙 **GitHub:** [GitHub Profile](https://github.com/DanSan0408e)
- ✉️ **Email:** san.dan0408@gmail.com