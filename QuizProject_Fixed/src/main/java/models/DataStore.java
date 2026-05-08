package models;

import constants.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DataStore {
    public static List<Student>      students  = new ArrayList<>();
    public static List<Quiz>         quizzes   = new ArrayList<>();
    public static List<Question>     questions = new ArrayList<>();
    public static List<ResultRecord> results   = new ArrayList<>();

    public static Student currentStudent = null;
    public static Quiz    selectedQuiz   = null;
    public static int     lastScore      = 0;
    public static int     lastTotal      = 0;

    // ── Load everything from DB at startup ────────────────────────────────
    static {
        loadStudents();
        loadQuizzes();
        loadQuestions();
        loadResults();
    }

    // ── Students ─────────────────────────────────────────────────────────
    public static void loadStudents() {
        students.clear();
        try (Connection con = DBConnection.getConnection();
             Statement  st  = con.createStatement();
             ResultSet  rs  = st.executeQuery("SELECT * FROM students")) {
            while (rs.next())
                students.add(new Student(rs.getString("name"), rs.getString("email"),
                        rs.getString("password"), rs.getString("roll_no")));
        } catch (SQLException e) { System.err.println("loadStudents: " + e.getMessage()); }
    }

    public static boolean addStudent(Student s) {
        String sql = "INSERT INTO students (name, email, password, roll_no) VALUES (?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getName());  ps.setString(2, s.getEmail());
            ps.setString(3, s.getPassword()); ps.setString(4, s.getRollNo());
            ps.executeUpdate();
            students.add(s);
            return true;
        } catch (SQLException e) { System.err.println("addStudent: " + e.getMessage()); return false; }
    }

    public static boolean deleteStudent(Student s) {
        String sql = "DELETE FROM students WHERE email = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getEmail());
            ps.executeUpdate();
            students.remove(s);
            return true;
        } catch (SQLException e) { System.err.println("deleteStudent: " + e.getMessage()); return false; }
    }

    // ── Quizzes ──────────────────────────────────────────────────────────
    public static void loadQuizzes() {
        quizzes.clear();
        try (Connection con = DBConnection.getConnection();
             Statement  st  = con.createStatement();
             ResultSet  rs  = st.executeQuery("SELECT * FROM quizzes")) {
            while (rs.next())
                quizzes.add(new Quiz(rs.getString("title"), rs.getString("subject"),
                        rs.getInt("time_limit"), rs.getString("difficulty")));
        } catch (SQLException e) { System.err.println("loadQuizzes: " + e.getMessage()); }
    }

    public static boolean addQuiz(Quiz q) {
        String sql = "INSERT INTO quizzes (title, subject, time_limit, difficulty) VALUES (?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, q.getTitle()); ps.setString(2, q.getSubject());
            ps.setInt(3, q.getTimeLimit()); ps.setString(4, q.getDifficulty());
            ps.executeUpdate();
            quizzes.add(q);
            return true;
        } catch (SQLException e) { System.err.println("addQuiz: " + e.getMessage()); return false; }
    }

    public static boolean deleteQuiz(Quiz q) {
        try (Connection con = DBConnection.getConnection()) {
            // delete questions first
            PreparedStatement ps1 = con.prepareStatement("DELETE FROM questions WHERE quiz_title = ?");
            ps1.setString(1, q.getTitle()); ps1.executeUpdate();
            // delete quiz
            PreparedStatement ps2 = con.prepareStatement("DELETE FROM quizzes WHERE title = ?");
            ps2.setString(1, q.getTitle()); ps2.executeUpdate();
            quizzes.remove(q);
            questions.removeIf(ques -> ques.getQuizTitle().equals(q.getTitle()));
            return true;
        } catch (SQLException e) { System.err.println("deleteQuiz: " + e.getMessage()); return false; }
    }

    // ── Questions ─────────────────────────────────────────────────────────
    public static void loadQuestions() {
        questions.clear();
        try (Connection con = DBConnection.getConnection();
             Statement  st  = con.createStatement();
             ResultSet  rs  = st.executeQuery("SELECT * FROM questions")) {
            while (rs.next())
                questions.add(new Question(
                        rs.getString("quiz_title"), rs.getString("question_text"),
                        rs.getString("option_a"),   rs.getString("option_b"),
                        rs.getString("option_c"),   rs.getString("option_d"),
                        rs.getString("correct_answer")));
        } catch (SQLException e) { System.err.println("loadQuestions: " + e.getMessage()); }
    }

    public static boolean addQuestion(Question q) {
        String sql = "INSERT INTO questions (quiz_title,question_text,option_a,option_b,option_c,option_d,correct_answer) VALUES (?,?,?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, q.getQuizTitle()); ps.setString(2, q.getQuestionText());
            ps.setString(3, q.getOptionA());   ps.setString(4, q.getOptionB());
            ps.setString(5, q.getOptionC());   ps.setString(6, q.getOptionD());
            ps.setString(7, q.getCorrectAnswer());
            ps.executeUpdate();
            questions.add(q);
            return true;
        } catch (SQLException e) { System.err.println("addQuestion: " + e.getMessage()); return false; }
    }

    public static boolean deleteQuestion(Question q) {
        String sql = "DELETE FROM questions WHERE quiz_title=? AND question_text=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, q.getQuizTitle()); ps.setString(2, q.getQuestionText());
            ps.executeUpdate();
            questions.remove(q);
            return true;
        } catch (SQLException e) { System.err.println("deleteQuestion: " + e.getMessage()); return false; }
    }

    // ── Results ───────────────────────────────────────────────────────────
    public static void loadResults() {
        results.clear();
        try (Connection con = DBConnection.getConnection();
             Statement  st  = con.createStatement();
             ResultSet  rs  = st.executeQuery("SELECT * FROM results ORDER BY attempt_date DESC")) {
            while (rs.next())
                results.add(new ResultRecord(
                        rs.getString("student_name"), rs.getString("roll_no"),
                        rs.getString("quiz_name"),    rs.getString("score"),
                        rs.getString("percentage"),   rs.getString("grade")));
        } catch (SQLException e) { System.err.println("loadResults: " + e.getMessage()); }
    }

    public static void saveResult(String studentName, String rollNo,
                                   String quizTitle, int score, int total) {
        double pct = total > 0 ? (score * 100.0 / total) : 0;
        String grade;
        if      (pct >= 90) grade = "A+";
        else if (pct >= 75) grade = "A";
        else if (pct >= 60) grade = "B";
        else if (pct >= 40) grade = "C";
        else                grade = "F";

        String scoreStr = score + "/" + total;
        String pctStr   = String.format("%.1f%%", pct);

        String sql = "INSERT INTO results (student_name, roll_no, quiz_name, score, percentage, grade) VALUES (?,?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, studentName); ps.setString(2, rollNo);
            ps.setString(3, quizTitle);   ps.setString(4, scoreStr);
            ps.setString(5, pctStr);      ps.setString(6, grade);
            ps.executeUpdate();
        } catch (SQLException e) { System.err.println("saveResult: " + e.getMessage()); }

        results.add(0, new ResultRecord(studentName, rollNo, quizTitle, scoreStr, pctStr, grade));
    }

    // ── ResultRecord inner class ──────────────────────────────────────────
    public static class ResultRecord {
        private final String studentName, rollNo, quizName, score, percentage, grade;
        public ResultRecord(String studentName, String rollNo, String quizName,
                            String score, String percentage, String grade) {
            this.studentName = studentName; this.rollNo = rollNo;
            this.quizName    = quizName;    this.score  = score;
            this.percentage  = percentage;  this.grade  = grade;
        }
        public String getStudentName() { return studentName; }
        public String getRollNo()      { return rollNo;      }
        public String getQuizName()    { return quizName;    }
        public String getScore()       { return score;       }
        public String getPercentage()  { return percentage;  }
        public String getGrade()       { return grade;       }
    }
}
