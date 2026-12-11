# Student Management System (SMS) — JDBC & DAO Pattern

A Java 21 console application using OOP, collections, JDBC, PostgreSQL, PreparedStatements and the DAO pattern.

## Features
- Encapsulated `Student`, `Course` and `Instructor` models. `UndergraduateStudent` and `GraduateStudent` inherit from `Student` and override GPA/type behavior.
- `List`, `Set` and `Map` collection examples are used in the service layer and model workflow. The database enforces unique course rosters and student-course enrollment pairs.
- PostgreSQL schema for students, instructors, courses and enrollments.
- DAO classes: `StudentDAO`, `CourseDAO`, `InstructorDAO`, `EnrollmentDAO`.
- PreparedStatements for all user-supplied SQL values. CRUD includes student create/list/delete, course create/list/delete, and enrollment create/update-grade/delete.
- JOIN report lists students, their courses and instructors, including students who have no enrollments.
- Input and database exception handling in the console application.

## Requirements
- JDK 21
- Maven 3.8+ (or IntelliJ IDEA Maven integration)
- PostgreSQL 14+

## Database setup
1. Open PostgreSQL (pgAdmin or psql) and create the database: `CREATE DATABASE university_sms;`
2. Connect to `university_sms`.
3. Run `src/main/resources/db/schema.sql`.
4. Set environment variables before running:
   - `DB_URL=jdbc:postgresql://localhost:5432/university_sms`
   - `DB_USER=your_postgres_username`
   - `DB_PASSWORD=your_postgres_password`

**Windows PowerShell example (current terminal only):**
```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/university_sms"
$env:DB_USER="postgres"
$env:DB_PASSWORD="your_actual_password"
```
Never put real credentials in Java source, `.env.example`, Git commits, screenshots or the public repository. `.env` is ignored by Git.

## Run in IntelliJ IDEA
1. Open the `StudentManagementSystem` folder (the folder containing `pom.xml`).
2. Allow IntelliJ to load the Maven project.
3. Set the three environment variables in Run → Edit Configurations → Environment variables.
4. Run `com.university.sms.app.Main`.

## Run with Maven
After setting the environment variables in your terminal:
```bash
mvn clean compile exec:java
```

## Console options
Add/list/delete students; add/list/delete courses; add instructors; enroll students; view the student-course JOIN report; update a grade; remove an enrollment.

## Git and GitHub collaboration workflow
The repository includes a `.gitignore` that excludes credentials and build/IDE files. To demonstrate feature branches and pull requests on GitHub, create the remote repository first, then use a workflow like:
```bash
git init
git add .
git commit -m "chore: initialize SMS project structure"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/student-management-system.git
git push -u origin main

git switch -c feature/student-management
# implement/review student feature, then:
git add . && git commit -m "feat: add student CRUD with JDBC DAO"
git push -u origin feature/student-management
````
Open a Pull Request on GitHub from `feature/student-management` into `main`, review it, and merge it. Repeat with branches such as `feature/course-enrollment` and `feature/join-report`. To practice merge conflicts, make different edits to the same README line on two branches, merge one, then resolve the conflict in the other.

## Notes
- `GraduateStudent` exposes `isInGoodStanding()` using a 3.0 threshold as a sample policy. The GPA value itself is stored consistently on a 4.0 scale.
- Instructor assignment is stored as `courses.instructor_id`; add the instructor before creating a course that references that instructor.
- This is an educational console project, not a production student information system.

Project status: Student Management System development in progress.