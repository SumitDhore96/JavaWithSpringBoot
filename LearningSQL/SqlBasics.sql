create database academy_db;
use academy_db;

create table students(
student_id int primary key,
full_name varchar(50) not null,
email varchar(50) unique,
age int,
course varchar(60));

insert into students(student_id, full_name, email, age, course)
values
(101, 'Shubham Dhamane', 'shubham@gmail.com', 19, 'IT'),
(102, 'Rakshak Dalvi', 'rakshak@gmail.com', 18, 'CS'),
(103, 'Ishan Gupta', 'ishan@gmail.com', 35, 'AIML'),
(104, 'Mayur Kamble', 'mayur@gmail.com', 52 , 'IT'),
(105, 'Atharv Kadam', 'atharv@gmail.com', 46, 'CS'),
(106, 'Sumit Dhamane', 'sumit@gmail.com', 45, 'IT'),
(107, 'Sumit Dhore', 'sumit123@gmail.com', 20, 'IT'),
(108, 'Swaraj Kadam', 'swaraj@gmail.com', 58, 'CS'),
(109, 'Soham chavan', 'soham@gmail.com', 14, 'IT'),
(110, 'Prasad Jodagudari', 'prasad@gmail.com', 47, 'AIML');

select * from students;

select full_name, course
From students
where age>= 20;

select * from students
where course = 'IT'
order by full_name asc;

update students
set course = "Spring Boot"
where student_id = 105;

delete from students
where student_id = 102;

select distinct course from students;

select count(*) as total_students
from students;

select course, count(*) as student_count
from students
group by course;

select avg(age) as average_age
from students;

select course, count(*) as student_count
from students
group by course
having count(*) >= 2;



create database college_db;
use college_db;

create table course(
course_id int primary key,
course_name varchar(60) not null,
fee int );

CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(60) NOT NULL,
    course_id INT,
    FOREIGN KEY (course_id) REFERENCES course(course_id)
);


insert into course(course_id, course_name, fee)
values(101, "Java", 65000),
(102, "Python", 60000),
(103, "C++", 68000),
(104, "C programming", 75000),
(105, ".Java", 70000),
(106, "Advance Java", 69000),
(107, "react", 99000),
(108, "MongoDB", 97000),
(109, "Web Computing", 25000),
(110, "Java", 30000);

INSERT INTO students
(student_id, student_name, course_id)
VALUES
(1, 'Rahul', 101),
(2, 'Amit', 101),
(3, 'Priya', 102),
(4, 'Sneha', 102),
(5, 'Rohit', 103),
(6, 'Neha', 101),
(7, 'Karan', 104);

select * from course;

select course_name, fee
from course 
where fee > 10000
order by fee desc;

update  course
SET fee = fee + 5000
WHERE course_id = 101;

delete from course
where course_id = 109;

SELECT
    COUNT(*) AS total_courses,
    AVG(fee) AS average_fee,
    MIN(fee) AS minimum_fee,
    MAX(fee) AS maximum_fee
FROM course;

SELECT
    c.course_name,
    COUNT(s.student_id) AS total_students
FROM course c
JOIN students s
ON c.course_id = s.course_id
GROUP BY c.course_id, c.course_name;