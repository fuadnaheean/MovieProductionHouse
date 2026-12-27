package com.spring26.section2.group13.movieproductionhouse;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        new HelloApplication().start(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}