package controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import models.DataStore;
import models.Question;
import models.Quiz;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class AddQuizFXMLController implements Initializable {

    // Quiz form
    @FXML private TextField        titleField;
    @FXML private TextField        subjectField;
    @FXML private TextField        timeLimitField;
    @FXML private ComboBox<String> difficultyBox;
    @FXML private Label            successLabel;
    @FXML private Label            errorLabel;
    @FXML private ListView<String> quizListView;

    // Question form
    @FXML private ComboBox<String> quizSelectBox;
    @FXML private TextField        questionField;
    @FXML private TextField        optAField;
    @FXML private TextField        optBField;
    @FXML private TextField        optCField;
    @FXML private TextField        optDField;
    @FXML private ComboBox<String> correctAnswerBox;
    @FXML private Label            qSuccessLabel;
    @FXML private Label            qErrorLabel;
    @FXML private ListView<String> questionListView;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        difficultyBox.getItems().addAll("Easy", "Medium", "Hard");
        difficultyBox.setValue("Easy");
        correctAnswerBox.getItems().addAll("A", "B", "C", "D");
        correctAnswerBox.setValue("A");
        DataStore.loadQuizzes();
        DataStore.loadQuestions();
        refreshQuizList();
        refreshQuizSelectBox();
        refreshQuestionList();
    }

    // ── QUIZ ─────────────────────────────────────────────────────────────
    @FXML
    private void addQuiz() {
        String title   = titleField.getText().trim();
        String subject = subjectField.getText().trim();
        String timeTxt = timeLimitField.getText().trim();
        String diff    = difficultyBox.getValue();
        errorLabel.setText(""); successLabel.setText("");

        if (title.isEmpty() || subject.isEmpty() || timeTxt.isEmpty()) {
            errorLabel.setText("All fields are required."); return;
        }
        int timeLimit;
        try { timeLimit = Integer.parseInt(timeTxt); }
        catch (NumberFormatException e) { errorLabel.setText("Time limit must be a number."); return; }

        Quiz quiz = new Quiz(title, subject, timeLimit, diff);
        if (DataStore.addQuiz(quiz)) {
            successLabel.setText("Quiz '" + title + "' added!");
            clearQuizFields();
            refreshQuizList();
            refreshQuizSelectBox();
        } else {
            errorLabel.setText("Failed to save quiz. Title may already exist.");
        }
    }

    @FXML
    private void deleteQuiz() {
        int idx = quizListView.getSelectionModel().getSelectedIndex();
        if (idx >= 0 && idx < DataStore.quizzes.size()) {
            Quiz q = DataStore.quizzes.get(idx);
            if (DataStore.deleteQuiz(q)) {
                refreshQuizList();
                refreshQuizSelectBox();
                refreshQuestionList();
                successLabel.setText("Quiz deleted.");
            } else {
                errorLabel.setText("Failed to delete quiz.");
            }
        } else {
            errorLabel.setText("Select a quiz to delete.");
        }
    }

    private void clearQuizFields() {
        titleField.clear(); subjectField.clear(); timeLimitField.clear();
        difficultyBox.setValue("Easy");
    }

    private void refreshQuizList() {
        quizListView.getItems().clear();
        for (Quiz q : DataStore.quizzes)
            quizListView.getItems().add(q.getTitle() + " | " + q.getSubject()
                    + " | " + q.getTimeLimit() + " min | " + q.getDifficulty());
    }

    private void refreshQuizSelectBox() {
        String prev = quizSelectBox.getValue();
        quizSelectBox.getItems().clear();
        for (Quiz q : DataStore.quizzes) quizSelectBox.getItems().add(q.getTitle());
        if (prev != null && quizSelectBox.getItems().contains(prev))
            quizSelectBox.setValue(prev);
        else if (!quizSelectBox.getItems().isEmpty())
            quizSelectBox.getSelectionModel().selectFirst();
        refreshQuestionList();
    }

    // ── QUESTION ─────────────────────────────────────────────────────────
    @FXML
    private void addQuestion() {
        String quiz  = quizSelectBox.getValue();
        String qText = questionField.getText().trim();
        String a = optAField.getText().trim(), b = optBField.getText().trim();
        String c = optCField.getText().trim(), d = optDField.getText().trim();
        String correct = correctAnswerBox.getValue();
        qErrorLabel.setText(""); qSuccessLabel.setText("");

        if (quiz == null || quiz.isEmpty()) { qErrorLabel.setText("Select a quiz first."); return; }
        if (qText.isEmpty() || a.isEmpty() || b.isEmpty() || c.isEmpty() || d.isEmpty()) {
            qErrorLabel.setText("All question fields are required."); return;
        }

        Question question = new Question(quiz, qText, a, b, c, d, correct);
        if (DataStore.addQuestion(question)) {
            qSuccessLabel.setText("Question added to '" + quiz + "'!");
            clearQuestionFields();
            refreshQuestionList();
        } else {
            qErrorLabel.setText("Failed to save question.");
        }
    }

    @FXML
    private void deleteQuestion() {
        int idx = questionListView.getSelectionModel().getSelectedIndex();
        String selectedQuiz = quizSelectBox.getValue();
        if (selectedQuiz == null) return;

        List<Question> filtered = new ArrayList<>();
        for (Question q : DataStore.questions)
            if (q.getQuizTitle().equals(selectedQuiz)) filtered.add(q);

        if (idx >= 0 && idx < filtered.size()) {
            if (DataStore.deleteQuestion(filtered.get(idx))) {
                refreshQuestionList();
                qSuccessLabel.setText("Question deleted.");
            } else {
                qErrorLabel.setText("Failed to delete question.");
            }
        } else {
            qErrorLabel.setText("Select a question to delete.");
        }
    }

    @FXML
    private void onQuizSelectChanged() { refreshQuestionList(); }

    private void clearQuestionFields() {
        questionField.clear();
        optAField.clear(); optBField.clear(); optCField.clear(); optDField.clear();
        correctAnswerBox.setValue("A");
    }

    private void refreshQuestionList() {
        questionListView.getItems().clear();
        String selectedQuiz = quizSelectBox.getValue();
        if (selectedQuiz == null) return;
        int num = 1;
        for (Question q : DataStore.questions)
            if (q.getQuizTitle().equals(selectedQuiz))
                questionListView.getItems().add(num++ + ". " + q.getQuestionText()
                        + "  [Ans: " + q.getCorrectAnswer() + "]");
    }
}
