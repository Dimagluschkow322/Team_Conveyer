package com.example.conveyer_;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("ConveyerView.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 640, 450);
        stage.setTitle("Conveyer");
        stage.setScene(scene);
        stage.show();
    }

    // ДОБАВЛЯЕМ ЭТОТ МЕТОД MAIN ВНУТРЬ APP
    // Он просто вызывает Launcher, чтобы обойти ошибку JavaFX
    public static void main(String[] args) {
        Launcher.main(args);
    }
}