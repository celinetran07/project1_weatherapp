package com.mycompany.weatherapp;

import java.io.IOException;
import javafx.scene.Scene;

/**
 *
 * @author Caelan Whitter
 */

//Helper class used to update the tiles
public class UpdateScene{
    
    public void updateOutput() throws IOException {
        var newScene = new Scene(new TileScreen(), 1500, 1500);
        App.stage.setScene(newScene);
        App.stage.show();
    }
    
}
