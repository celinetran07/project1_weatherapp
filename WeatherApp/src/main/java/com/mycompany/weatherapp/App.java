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
 * 
 * @author Sergio Segrera   
 * @author Caelan Witter
 * @author Celine Tran
 * Code taken from example code of Carlton Davis.
 * 
 */
public class App extends Application {
    //Allows the stage be easily accessible
    public static Stage stage;

    @Override
    public void start(Stage stage) throws IOException {
        TileScreen tileScreen = new TileScreen();
        var scene = new Scene(tileScreen, 1500, 1500);
        App.stage= stage;

        //Set the active scene
        this.stage.setScene(scene);
        this.stage.show();
        
        // Make sure the application quits completely on close
        stage.setOnCloseRequest(t -> {
            Platform.exit();
            System.exit(0);
        });
    }
    
    // Launches the applciation
    public static void main(String[] args) {
        launch();
    }

}