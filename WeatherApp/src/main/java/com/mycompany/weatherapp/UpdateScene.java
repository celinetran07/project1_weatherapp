package com.mycompany.weatherapp;

import java.io.IOException;
import javafx.scene.Scene;

/**
 *Helper class used to update the tiles
 * 
 * @author Caelan Whitter
 */
public class UpdateScene{
    
    public void updateOutput() throws IOException {
        var newScene = new Scene(new TileScreen(), 2400, 1200);
        App.stage.setScene(newScene);
        App.stage.show();
    }
    
}
