package com.spring26.section2.group13.movieproductionhouse.helpers;

import com.spring26.section2.group13.movieproductionhouse.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneSwitcher {

    public static void sceneSwitch(ActionEvent actionEvent, String fxmlFile, String title) throws IOException {
        var resource = HelloApplication.class.getResource(fxmlFile);
        if (resource == null) {
            throw new IOException("FXML resource not found: " + fxmlFile);
        }
        FXMLLoader fxmlLoader = new FXMLLoader(resource);
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setTitle(title);
        stage.setScene(scene);
        stage.show();
    }
}