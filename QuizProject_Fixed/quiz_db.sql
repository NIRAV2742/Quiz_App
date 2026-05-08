-- ============================================================
--  quiz_db  —  XAMPP / phpMyAdmin માં run કરો
-- ============================================================
CREATE DATABASE IF NOT EXISTS quiz_db;
USE quiz_db;

-- Students table
CREATE TABLE IF NOT EXISTS students (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    name     VARCHAR(100) NOT NULL,
    email    VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    roll_no  VARCHAR(50)  NOT NULL UNIQUE
);

-- Quizzes table
CREATE TABLE IF NOT EXISTS quizzes (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    title      VARCHAR(150) NOT NULL,
    subject    VARCHAR(100) NOT NULL,
    time_limit INT          NOT NULL,
    difficulty VARCHAR(20)  NOT NULL
);

-- Questions table
CREATE TABLE IF NOT EXISTS questions (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    quiz_title     VARCHAR(150) NOT NULL,
    question_text  TEXT         NOT NULL,
    option_a       VARCHAR(255) NOT NULL,
    option_b       VARCHAR(255) NOT NULL,
    option_c       VARCHAR(255) NOT NULL,
    option_d       VARCHAR(255) NOT NULL,
    correct_answer CHAR(1)      NOT NULL
);

-- Results table
CREATE TABLE IF NOT EXISTS results (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    roll_no      VARCHAR(50)  NOT NULL,
    quiz_name    VARCHAR(150) NOT NULL,
    score        VARCHAR(20)  NOT NULL,
    percentage   VARCHAR(20)  NOT NULL,
    grade        VARCHAR(5)   NOT NULL,
    attempt_date TIMESTAMP    DEFAULT CURRENT_TIMESTAMP
);

-- ── Sample data ──────────────────────────────────────────────

INSERT INTO students (name, email, password, roll_no) VALUES
  ('Rahul Shah',  'rahul@gmail.com', '1234', 'STU001'),
  ('Priya Patel', 'priya@gmail.com', '1234', 'STU002');

INSERT INTO quizzes (title, subject, time_limit, difficulty) VALUES
  ('Science Quiz', 'Science',     10, 'Easy'),
  ('Maths Quiz',   'Mathematics', 15, 'Medium');

INSERT INTO questions (quiz_title, question_text, option_a, option_b, option_c, option_d, correct_answer) VALUES
  ('Science Quiz', 'What is the chemical symbol for water?', 'H2O', 'CO2', 'O2', 'NaCl', 'A'),
  ('Science Quiz', 'Which planet is closest to the Sun?',    'Venus', 'Mercury', 'Earth', 'Mars', 'B'),
  ('Science Quiz', 'What is the speed of light?',            '3x10^8 m/s', '3x10^6 m/s', '3x10^4 m/s', '3x10^10 m/s', 'A'),
  ('Maths Quiz',   'What is 12 x 12?',                       '144', '124', '134', '154', 'A'),
  ('Maths Quiz',   'Value of pi to 2 decimal places?',       '3.41', '3.14', '3.12', '3.16', 'B'),
  ('Maths Quiz',   'What is sqrt(144)?',                     '11', '13', '12', '14', 'C');
