package controllers;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.Duration;
import models.DataStore;
import models.Question;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class QuizAttemptController implements Initializable {

    @FXML private Label        questionLabel;
    @FXML private Label        questionCountLabel;
    @FXML private Label        timerLabel;
    @FXML private RadioButton  optionA, optionB, optionC, optionD;
    @FXML private ToggleGroup  optionsGroup;
    @FXML private ProgressBar  progressBar;
    @FXML private Button       nextButton;

    private List<Question> questions;
    private int  currentIndex = 0;
    private int  score        = 0;
    private int  timeSeconds;
    private Timeline timer;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Load only the questions that belong to the selected quiz
        questions = new ArrayList<>();
        if (DataStore.selectedQuiz != null) {
            String quizTitle = DataStore.selectedQuiz.getTitle();
            for (Question q : DataStore.questions) {
                if (q.getQuizTitle().equals(quizTitle)) questions.add(q);
            }
            timeSeconds = DataStore.selectedQuiz.getTimeLimit() * 60;
        } else {
            // fallback: all questions
            questions.addAll(DataStore.questions);
            timeSeconds = 600;
        }

        optionsGroup = new ToggleGroup();
        optionA.setToggleGroup(optionsGroup);
        optionB.setToggleGroup(optionsGroup);
        optionC.setToggleGroup(optionsGroup);
        optionD.setToggleGroup(optionsGroup);

        if (questions.isEmpty()) {
            questionLabel.setText("No questions available for this quiz.");
            nextButton.setDisable(true);
        } else {
            loadQuestion();
            startTimer();
        }
    }

    private void loadQuestion() {
        if (currentIndex >= questions.size()) { finishQuiz(null); return; }
        Question q = questions.get(currentIndex);
        questionLabel.setText((currentIndex + 1) + ". " + q.getQuestionText());
        questionCountLabel.setText("Question " + (currentIndex + 1) + " of " + questions.size());
        optionA.setText("A. " + q.getOptionA());
        optionB.setText("B. " + q.getOptionB());
        optionC.setText("C. " + q.getOptionC());
        optionD.setText("D. " + q.getOptionD());
        optionsGroup.selectToggle(null);
        progressBar.setProgress((double) currentIndex / questions.size());
        nextButton.setText(currentIndex == questions.size() - 1 ? "Finish Quiz" : "Next Question ➡");
    }

    private void startTimer() {
        timer = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            timeSeconds--;
            int min = timeSeconds / 60, sec = timeSeconds % 60;
            timerLabel.setText(String.format("Time: %02d:%02d", min, sec));
            if (timeSeconds <= 0) { timer.stop(); finishQuiz(null); }
        }));
        timer.setCycleCount(Timeline.INDEFINITE);
        timer.play();
    }

    @FXML
    private void nextQuestion(javafx.event.ActionEvent event) {
        RadioButton selected = (RadioButton) optionsGroup.getSelectedToggle();
        if (selected != null) {
            String answer = selected.getText().substring(0, 1);
            if (answer.equals(questions.get(currentIndex).getCorrectAnswer())) score++;
        }
        currentIndex++;
        if (currentIndex >= questions.size()) finishQuiz(event);
        else loadQuestion();
    }

    @FXML
    private void finishQuiz(javafx.event.ActionEvent event) {
        if (timer != null) timer.stop();
        DataStore.lastScore = score;
        DataStore.lastTotal = questions.size();

        // Save result to history
        if (DataStore.currentStudent != null && DataStore.selectedQuiz != null) {
            DataStore.saveResult(
                    DataStore.currentStudent.getName(),
                    DataStore.currentStudent.getRollNo(),
                    DataStore.selectedQuiz.getTitle(),
                    score, questions.size());
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/studentResult.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage;
            if (event != null)
                stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            else
                stage = (Stage) questionLabel.getScene().getWindow();
            stage.setTitle("Quiz Result");
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.show();
        } catch (Exception e) { e.printStackTrace(); }
    }
}
