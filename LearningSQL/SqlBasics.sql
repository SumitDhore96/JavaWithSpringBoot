

CREATE DATABASE academy_db;

USE academy_db;
CREATE TABLE students (
    student_id INT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    age INT,
    course VARCHAR(100)
);

CREATE TABLE courses (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    fee DECIMAL(10,2) NOT NULL
);
INSERT INTO students
(student_id, full_name, email, age, course)
VALUES
(101, 'Sumit Dhore', 'sumit@gmail.com', 20, 'Java'),
(102, 'Rahul Patil', 'rahul@gmail.com', 21, 'Python'),
(103, 'Amit Sharma', 'amit@gmail.com', 22, 'Spring Boot'),
(104, 'Priya Sharma', 'priya@gmail.com', 20, 'Java'),
(105, 'Sneha Patil', 'sneha@gmail.com', 21, 'Web Development');

INSERT INTO courses
(course_id, course_name, fee)
VALUES
(1, 'Java', 5000.00),
(2, 'Python', 4500.00),
(3, 'Spring Boot', 6000.00),
(4, 'Web Development', 4000.00),
(5, 'Data Science', 8000.00);

SELECT * FROM students;

INSERT INTO students
VALUES (106, 'Rohit Kumar', 'rohit@gmail.com', 22, 'Java');

UPDATE students
SET course = 'Spring Boot'
WHERE student_id = 101;

DELETE FROM students
WHERE student_id = 105;

SELECT * FROM courses;

INSERT INTO courses
VALUES (6, 'Advanced Java', 7000.00);

UPDATE courses
SET fee = 7500.00
WHERE course_id = 1;

DELETE FROM courses
WHERE course_id = 5;

SELECT * FROM students
WHERE course = 'Java';

SELECT * FROM students
WHERE age > 20;

SELECT COUNT(*) AS total_students
FROM students;

SELECT *
FROM courses
ORDER BY fee DESC
LIMIT 1;