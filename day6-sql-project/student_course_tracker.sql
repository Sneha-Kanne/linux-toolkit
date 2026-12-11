PRAGMA foreign_keys = ON;

-- Create Students table
CREATE TABLE Students (
    student_id INTEGER PRIMARY KEY,
    name TEXT NOT NULL,
    email TEXT UNIQUE,
    year INTEGER
);

-- Create Courses table
CREATE TABLE Courses (
    course_id INTEGER PRIMARY KEY,
    course_name TEXT NOT NULL,
    duration_weeks INTEGER
);

-- Create Enrollments table with foreign keys
CREATE TABLE Enrollments (
    enrollment_id INTEGER PRIMARY KEY,
    student_id INTEGER,
    course_id INTEGER,
    FOREIGN KEY (student_id) REFERENCES Students(student_id),
    FOREIGN KEY (course_id) REFERENCES Courses(course_id)
);

-- Insert 5 fictional students
INSERT INTO Students VALUES
(1, 'Asha', 'asha@example.com', 1),
(2, 'Rahul', 'rahul@example.com', 2),
(3, 'Meera', 'meera@example.com', 1),
(4, 'Kiran', 'kiran@example.com', 3),
(5, 'Anu', 'anu@example.com', 2);

-- Insert 3 courses
INSERT INTO Courses VALUES
(101, 'SQL Foundations', 2),
(102, 'Web Development', 4),
(103, 'Python Basics', 3);

-- Insert 6 enrollments
INSERT INTO Enrollments VALUES
(1, 1, 101),
(2, 2, 102),
(3, 3, 101),
(4, 4, 103),
(5, 5, 102),
(6, 1, 103);

-- Query 1: Display all students
SELECT * FROM Students;

-- Query 2: Display selected columns
SELECT name, year FROM Students;

-- Query 3: Filter students by year
SELECT * FROM Students WHERE year = 1;

-- Query 4: Sort students by name
SELECT name, year FROM Students ORDER BY name ASC;

-- Query 5: Display only the first student
SELECT * FROM Students LIMIT 1;

-- Query 6: Count all students
SELECT COUNT(*) AS total_students FROM Students;

-- Query 7: Count students in each year
SELECT year, COUNT(*) AS student_count
FROM Students
GROUP BY year
ORDER BY year;

-- Query 8: Join all three tables
SELECT Students.name, Courses.course_name
FROM Enrollments
INNER JOIN Students ON Enrollments.student_id = Students.student_id
INNER JOIN Courses ON Enrollments.course_id = Courses.course_id;

-- Safe UPDATE: change Rahul's year
UPDATE Students SET year = 3 WHERE student_id = 2;
SELECT * FROM Students WHERE student_id = 2;

-- Safe DELETE demonstration using a temporary record
INSERT INTO Students VALUES (99, 'Temporary', 'temporary@example.com', 1);
SELECT * FROM Students WHERE student_id = 99;
DELETE FROM Students WHERE student_id = 99;
SELECT * FROM Students WHERE student_id = 99;
