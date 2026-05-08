package controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import models.DataStore;

import java.net.URL;
import java.util.ResourceBundle;

public class StudentResultController implements Initializable {

    @FXML private Label studentNameLabel;
    @FXML private Label quizNameLabel;
    @FXML private Label scoreLabel;
    @FXML private Label totalLabel;
    @FXML private Label percentLabel;
    @FXML private Label gradeLabel;
    @FXML private Label resultMessageLabel;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        int score = DataStore.lastScore;
        int total = DataStore.lastTotal == 0 ? DataStore.questions.size() : DataStore.lastTotal;

        if (DataStore.currentStudent != null)
            studentNameLabel.setText("Student: " + DataStore.currentStudent.getName()
                    + "  |  Roll No: " + DataStore.currentStudent.getRollNo());

        if (DataStore.selectedQuiz != null)
            quizNameLabel.setText("Quiz: " + DataStore.selectedQuiz.getTitle()
                    + "  |  Subject: " + DataStore.selectedQuiz.getSubject());

        scoreLabel.setText(score + " / " + total);
        totalLabel.setText("Total Questions: " + total);

        double percent = total > 0 ? (score * 100.0 / total) : 0;
        percentLabel.setText(String.format("%.1f%%", percent));

        String grade, message;
        if      (percent >= 90) { grade = "A+"; message = "Excellent! Outstanding performance!"; }
        else if (percent >= 75) { grade = "A";  message = "Great job! Well done!"; }
        else if (percent >= 60) { grade = "B";  message = "Good work! Keep it up!"; }
        else if (percent >= 40) { grade = "C";  message = "Average. Try to improve!"; }
        else                    { grade = "F";  message = "Need improvement. Study more!"; }

        gradeLabel.setText("Grade: " + grade);
        resultMessageLabel.setText(message);
    }

    @FXML
    private void goToDashboard(javafx.event.ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/studentDashboard.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Student Dashboard");
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.show();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    private void viewLeaderboard(javafx.event.ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/leaderboard.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Leaderboard");
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.show();
        } catch (Exception e) { e.printStackTrace(); }
    }
}
