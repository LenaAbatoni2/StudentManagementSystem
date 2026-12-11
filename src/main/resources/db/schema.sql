-- Create the database separately: CREATE DATABASE university_sms;
-- Then connect to university_sms and run this script.
CREATE TABLE IF NOT EXISTS students (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(80) NOT NULL,
    last_name VARCHAR(80) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    student_type VARCHAR(20) NOT NULL CHECK (student_type IN ('UNDERGRADUATE','GRADUATE')),
    gpa NUMERIC(3,2) NOT NULL DEFAULT 0 CHECK (gpa BETWEEN 0 AND 4)
);
CREATE TABLE IF NOT EXISTS instructors (
    id BIGSERIAL PRIMARY KEY, first_name VARCHAR(80) NOT NULL, last_name VARCHAR(80) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE, department VARCHAR(100) NOT NULL
);
CREATE TABLE IF NOT EXISTS courses (
    id BIGSERIAL PRIMARY KEY, course_code VARCHAR(20) NOT NULL UNIQUE,
    title VARCHAR(150) NOT NULL, credits INTEGER NOT NULL CHECK (credits BETWEEN 1 AND 10),
    instructor_id BIGINT REFERENCES instructors(id) ON DELETE SET NULL
);
CREATE TABLE IF NOT EXISTS enrollments (
    student_id BIGINT NOT NULL REFERENCES students(id) ON DELETE CASCADE,
    course_id BIGINT NOT NULL REFERENCES courses(id) ON DELETE CASCADE,
    enrollment_date DATE NOT NULL DEFAULT CURRENT_DATE, grade NUMERIC(5,2) CHECK (grade BETWEEN 0 AND 100),
    PRIMARY KEY (student_id, course_id)
);
CREATE INDEX IF NOT EXISTS idx_enrollments_course ON enrollments(course_id);
