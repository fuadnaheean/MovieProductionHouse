package com.spring26.section2.group13.movieproductionhouse;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        initializeSampleData();
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("login-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 720, 560);
        stage.setTitle("Movie Production House");
        stage.setScene(scene);
        stage.show();
    }

    private void initializeSampleData() {
        if (!new File("data/movies.bin").exists()) {
            DummyDataGenerator.addMovies();
        }
        if (!new File("data/complaints.bin").exists()) {
            DummyDataGenerator.addComplaints();
        }
        if (!new File("data/complianceTasks.bin").exists()) {
            DummyDataGenerator.addComplianceTasks();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}