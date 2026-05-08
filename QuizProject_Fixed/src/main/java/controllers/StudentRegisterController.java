package controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import models.DataStore;
import models.Student;

public class StudentRegisterController {

    @FXML private TextField     nameField;
    @FXML private TextField     emailField;
    @FXML private TextField     rollNoField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Label         errorLabel;
    @FXML private Label         successLabel;

    @FXML
    private void register(javafx.event.ActionEvent event) {
        String name    = nameField.getText().trim();
        String email   = emailField.getText().trim();
        String rollNo  = rollNoField.getText().trim();
        String password = passwordField.getText().trim();
        String confirm  = confirmPasswordField.getText().trim();

        errorLabel.setText(""); successLabel.setText("");

        if (name.isEmpty() || email.isEmpty() || rollNo.isEmpty() || password.isEmpty()) {
            errorLabel.setText("All fields are required."); return;
        }
        if (!password.equals(confirm)) {
            errorLabel.setText("Passwords do not match."); return;
        }
        for (Student s : DataStore.students) {
            if (s.getEmail().equalsIgnoreCase(email)) {
                errorLabel.setText("Email already registered."); return;
            }
        }

        Student newStudent = new Student(name, email, password, rollNo);
        if (DataStore.addStudent(newStudent)) {
            successLabel.setText("Registration successful! Please login.");
            clearFields();
        } else {
            errorLabel.setText("Registration failed. Roll No or Email may already exist.");
        }
    }

    @FXML
    private void goToLogin(javafx.event.ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/quiz/hello-view.fxml"));
            Scene scene = new Scene(loader.load(), 700, 500);
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Quiz App - Login");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void clearFields() {
        nameField.clear(); emailField.clear(); rollNoField.clear();
        passwordField.clear(); confirmPasswordField.clear();
    }
}
