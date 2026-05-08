package controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class AdminHomeScreenController implements Initializable {

    @FXML private TabPane adminTabPane;
    @FXML private Tab addQuizTab;
    @FXML private Tab manageStudentsTab;
    @FXML private Tab allResultsTab;
    @FXML private Tab analyticsTab;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        loadTab(addQuizTab, "/fxml/AddQuizFXML.fxml");
        loadTab(manageStudentsTab, "/fxml/manageStudents.fxml");
        loadTab(allResultsTab, "/fxml/allResults.fxml");
        loadTab(analyticsTab, "/fxml/analytics.fxml");
    }

    private void loadTab(Tab tab, String fxmlPath) {
        try {
            Parent node = FXMLLoader.load(getClass().getResource(fxmlPath));
            tab.setContent(node);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void logout(javafx.event.ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/quiz/hello-view.fxml"));
            Scene scene = new Scene(loader.load(), 700, 500);
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Quiz App");
            stage.setScene(scene);
            stage.setMaximized(false);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
