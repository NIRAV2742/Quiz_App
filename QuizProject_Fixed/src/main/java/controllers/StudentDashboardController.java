package controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import models.DataStore;
import models.Quiz;

import java.net.URL;
import java.util.ResourceBundle;

public class StudentDashboardController implements Initializable {

    @FXML private Label           welcomeLabel;
    @FXML private Label           rollNoLabel;
    @FXML private ListView<String> quizListView;
    @FXML private Label           totalQuizzesLabel;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        if (DataStore.currentStudent != null) {
            welcomeLabel.setText("Welcome, " + DataStore.currentStudent.getName() + "!");
            rollNoLabel.setText("Roll No: " + DataStore.currentStudent.getRollNo());
        }
        totalQuizzesLabel.setText(String.valueOf(DataStore.quizzes.size()));
        refreshQuizList();
    }

    private void refreshQuizList() {
        quizListView.getItems().clear();
        for (Quiz q : DataStore.quizzes) {
            quizListView.getItems().add(
                    q.getTitle() + " | " + q.getSubject()
                    + " | " + q.getTimeLimit() + " min | " + q.getDifficulty());
        }
    }

    @FXML
    private void startQuiz(javafx.event.ActionEvent event) {
        int idx = quizListView.getSelectionModel().getSelectedIndex();
        if (idx < 0 || idx >= DataStore.quizzes.size()) {
            // Show alert asking student to select a quiz
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Quiz Selected");
            alert.setHeaderText(null);
            alert.setContentText("Please select a quiz from the list first.");
            alert.showAndWait();
            return;
        }
        DataStore.selectedQuiz = DataStore.quizzes.get(idx);
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/quizAttempt.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Quiz - " + DataStore.selectedQuiz.getTitle());
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.show();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    private void viewResults(javafx.event.ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/studentResult.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setTitle("My Results");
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

    @FXML
    private void logout(javafx.event.ActionEvent event) {
        DataStore.currentStudent = null;
        DataStore.selectedQuiz   = null;
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/quiz/hello-view.fxml"));
            Scene scene = new Scene(loader.load(), 700, 500);
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Quiz App");
            stage.setScene(scene);
            stage.setMaximized(false);
            stage.show();
        } catch (Exception e) { e.printStackTrace(); }
    }
}
