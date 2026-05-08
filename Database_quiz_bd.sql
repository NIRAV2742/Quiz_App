-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: May 08, 2026 at 05:34 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `quiz_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `questions`
--

CREATE TABLE `questions` (
  `id` int(11) NOT NULL,
  `quiz_title` varchar(150) NOT NULL,
  `question_text` text NOT NULL,
  `option_a` varchar(255) NOT NULL,
  `option_b` varchar(255) NOT NULL,
  `option_c` varchar(255) NOT NULL,
  `option_d` varchar(255) NOT NULL,
  `correct_answer` char(1) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `questions`
--

INSERT INTO `questions` (`id`, `quiz_title`, `question_text`, `option_a`, `option_b`, `option_c`, `option_d`, `correct_answer`) VALUES
(1, 'Science Quiz', 'What is the chemical symbol for water?', 'H2O', 'CO2', 'O2', 'NaCl', 'A'),
(2, 'Science Quiz', 'Which planet is closest to the Sun?', 'Venus', 'Mercury', 'Earth', 'Mars', 'B'),
(3, 'Science Quiz', 'What is the speed of light?', '3x10^8 m/s', '3x10^6 m/s', '3x10^4 m/s', '3x10^10 m/s', 'A'),
(4, 'Maths Quiz', 'What is 12 x 12?', '144', '124', '134', '154', 'A'),
(5, 'Maths Quiz', 'Value of pi to 2 decimal places?', '3.41', '3.14', '3.12', '3.16', 'B'),
(6, 'Maths Quiz', 'What is sqrt(144)?', '11', '13', '12', '14', 'C'),
(7, 'Science Quiz', 'What planet is known as the Red Planet?', 'Earth', 'Venus', 'Mars', 'Jupiter', 'C'),
(8, 'OOP', 'Which feature of Java enables platform independence?', 'JVM', 'JDK', 'JRE', 'Bytecode', 'D'),
(9, 'OOP', 'Which keyword is used to prevent method overriding in java?', 'static', 'final', 'const', 'private', 'B'),
(10, 'OOP', 'Which collection does NOT allow duplicate elements?', 'List', 'ArrayList', 'Set', 'Vector', 'C'),
(11, 'OOP', 'Which exception is thrown when dividing by zero ?', 'NullPointerException', 'ArithmeticException', 'IOException', 'NumberFormatException', 'B'),
(12, 'OOP', 'Which memory area stores method calls and local variables?', 'Heap', 'Stack', 'Method Area', 'Register', 'B'),
(13, 'OOP', 'Which class is immutable in java?', 'String', 'StringBuilder', 'StringBuffer', 'ArrayList', 'A');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `questions`
--
ALTER TABLE `questions`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `questions`
--
ALTER TABLE `questions`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
