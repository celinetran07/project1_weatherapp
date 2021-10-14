package com.mycompany.weatherapp;

import java.io.IOException;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


/**
 * JavaFX App
 */
public class App extends Application {
    
    public static Stage stage;

    @Override
    public void start(Stage stage) throws IOException {
        TileScreen tileScreen = new TileScreen();
        var scene = new Scene(tileScreen, 1500, 1500);
        App.stage= stage;

        this.stage.setScene(scene);
        this.stage.show();
        
        stage.setOnCloseRequest(t -> {
            Platform.exit();
            System.exit(0);
        });
    }

    public static void main(String[] args) {
        launch();
    }

}