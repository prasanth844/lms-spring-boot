# Learning Management System (LMS)

A basic Learning Management System built using **Spring Boot**, **Thymeleaf**, and **MySQL**.  
This project demonstrates core backend concepts such as role-based access, session handling, and database relationships.

---

## 🚀 Features

### 👨‍💼 Admin
- Login as admin
- Add new courses
- View all available courses
- Cannot enroll in courses

### 👨‍🎓 Student
- Register and login
- View available courses
- Enroll in courses
- View enrolled courses on dashboard
- Duplicate enrollment prevention

---

## 🔐 Role-Based Access Control
- Two roles: **ADMIN** and **STUDENT**
- Role checks are enforced at both:
    - Backend (Controller level)
    - Frontend (Thymeleaf UI)
- Admins cannot enroll
- Students cannot add courses

---

## 🛠 Tech Stack
- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- Thymeleaf
- MySQL
- Bootstrap (for UI)

---

## 🗄 Database Schema

### Users
- `id`
- `name`
- `email`
- `password`
- `role`

### Courses
- `id`
- `title`
- `description`

### Enrollments
- `id`
- `user_id` (FK)
- `course_id` (FK)

---

## ▶️ How to Run the Project

1. Clone the repository
2. Create a MySQL database named `lms`
3. Update database credentials in `application.properties`
4. Run the application:
   ```bash
   mvn spring-boot:run
