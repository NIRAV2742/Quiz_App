package controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import models.DataStore;
import models.Student;

import java.net.URL;
import java.util.ResourceBundle;

public class LeaderboardController implements Initializable {

    @FXML private TableView<LeaderboardEntry> leaderboardTable;
    @FXML private TableColumn<LeaderboardEntry, Integer> rankCol;
    @FXML private TableColumn<LeaderboardEntry, String> nameCol;
    @FXML private TableColumn<LeaderboardEntry, String> rollCol;
    @FXML private TableColumn<LeaderboardEntry, String> scoreCol;
    @FXML private TableColumn<LeaderboardEntry, String> gradeCol;

    public static class LeaderboardEntry {
        private int rank;
        private String name;
        private String rollNo;
        private String score;
        private String grade;

        public LeaderboardEntry(int rank, String name, String rollNo, String score, String grade) {
            this.rank = rank;
            this.name = name;
            this.rollNo = rollNo;
            this.score = score;
            this.grade = grade;
        }
        public int getRank() { return rank; }
        public String getName() { return name; }
        public String getRollNo() { return rollNo; }
        public String getScore() { return score; }
        public String getGrade() { return grade; }
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        rankCol.setCellValueFactory(new PropertyValueFactory<>("rank"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        rollCol.setCellValueFactory(new PropertyValueFactory<>("rollNo"));
        scoreCol.setCellValueFactory(new PropertyValueFactory<>("score"));
        gradeCol.setCellValueFactory(new PropertyValueFactory<>("grade"));

        // Sample data (in real app, load from DB)
        int rank = 1;
        for (Student s : DataStore.students) {
            String score = rank == 1 ? "3/3" : "2/3";
            String grade = rank == 1 ? "A+" : "B";
            leaderboardTable.getItems().add(
                    new LeaderboardEntry(rank++, s.getName(), s.getRollNo(), score, grade));
        }
    }

    @FXML
    private void goBack(javafx.event.ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/studentDashboard.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Student Dashboard");
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
