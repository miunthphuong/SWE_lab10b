# MyStudentMgmtApp — Lab 10b

A Spring Boot application demonstrating Spring Data JPA with MySQL, implementing a Student Management system with related entities: Classroom, Transcript, and Course.

---

## Tech Stack

- Java 25
- Spring Boot 4.1.0
- Spring Data JPA
- Hibernate 7.4.1
- MySQL 8.0
- Lombok
- Maven

---

## Project Structure

```
src/main/java/edu/miu/cs/lab10b/studentmgmt/
├── model/
│   ├── Student.java
│   ├── Classroom.java
│   ├── Transcript.java
│   └── Course.java
├── repository/
│   └── StudentRepository.java
└── MyStudentMgmtAppApplication.java
```

---

## Entity Relationships

```
Classroom  ──(1:N)──  Student  ──(1:1)──  Transcript
                         │
                       (M:N)
                         │
                       Course
```

- **Student — Classroom**: Many-to-One (many students belong to one classroom)
- **Student — Transcript**: One-to-One (each student has one transcript)
- **Student — Course**: Many-to-Many (students enroll in multiple courses)

---

## Database Configuration

Create a MySQL database and update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/your_database_name
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Required: Enable AUTO_INCREMENT on all ID columns

Run this SQL once before starting the app (if tables were created without AUTO_INCREMENT):

```sql
SET FOREIGN_KEY_CHECKS = 0;

ALTER TABLE classrooms  MODIFY classroom_id  BIGINT NOT NULL AUTO_INCREMENT;
ALTER TABLE students    MODIFY student_id    BIGINT NOT NULL AUTO_INCREMENT;
ALTER TABLE transcripts MODIFY transcript_id BIGINT NOT NULL AUTO_INCREMENT;
ALTER TABLE courses     MODIFY course_id     BIGINT NOT NULL AUTO_INCREMENT;

SET FOREIGN_KEY_CHECKS = 1;
```

---

## Running the App

```bash
mvn clean spring-boot:run
```

On success, you should see:

```
Hibernate: insert into classrooms (building_name, room_number) values (?, ?)
Hibernate: insert into transcripts (degree_title) values (?)
Hibernate: insert into students (cgpa, classroom_id, ...) values (?, ?, ...)
Hibernate: insert into courses (course_code, course_name) values (?, ?)
Hibernate: insert into students_courses (student_id, course_id) values (?, ?)
Saved student: Student{studentId=1, studentNumber='000-61-0001', firstName='Anna', ...}
```

---

## Sample Data (loaded on startup)

| Field           | Value                      |
|----------------|----------------------------|
| Student Number  | 000-61-0001                |
| Name            | Anna Lynn Smith            |
| CGPA            | 3.45                       |
| Enrollment Date | 2019-05-24                 |
| Transcript      | BS Computer Science        |
| Classroom       | McLaughlin building, M105  |
| Course          | CS401 — Modern Programming Practices |

---

## View All Data (SQL)

```sql
SELECT * FROM classrooms;
SELECT * FROM transcripts;
SELECT * FROM students;
SELECT * FROM courses;
SELECT * FROM students_courses;
```

---

## Grant Full DB Access to a User

```sql
GRANT ALL PRIVILEGES ON *.* TO 'username'@'localhost' WITH GRANT OPTION;
FLUSH PRIVILEGES;
```