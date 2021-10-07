package com.mycompany.weatherapp;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;

import com.google.gson.Gson;

import eu.hansolo.tilesfx.TileBuilder;
import eu.hansolo.tilesfx.Tile.SkinType;
import eu.hansolo.tilesfx.Tile.TextSize;
import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;


public class TileScreen extends HBox {
    private Country[] countries;
    private City[] cities;

    public TileScreen() throws IOException {
        Gson gson = new Gson();

        BufferedReader bufferedReader = new BufferedReader(new FileReader("./src/main/json/countries.json"));
        this.countries = gson.fromJson(bufferedReader, Country[].class);
        bufferedReader.close();

        bufferedReader = new BufferedReader(new FileReader("./src/main/json/cities.json"));
        this.cities = gson.fromJson(bufferedReader, City[].class);

        this.buildScreen();
    }

    private void buildScreen() throws IOException {
        var locale = new Locale("en", "CA");

        // Create Clock Tile
        var clockTile = TileBuilder.create()
                .skinType(SkinType.CLOCK)
                .prefSize(350, 300)
                .title("Current time")
                .dateVisible(true)
                .locale(locale)
                .running(true)
                .build();

        // Create City Choice Box Tile
        var countryComboBox = new ComboBox<Country>();

        for (Country country : countries) {
            countryComboBox.getItems().add(country);
        }

        var choiceBoxLabel = new Label("Choose a Country: ");
        choiceBoxLabel.setTextFill(Color.WHITE);

        var choiceBoxHBox = new HBox(countryComboBox);

        var choiceBoxFlowPane = new FlowPane(choiceBoxLabel, choiceBoxHBox);

        countryComboBox.setOnAction((event) -> {
            Country country = countryComboBox.getValue();
            for (City city : this.cities) {
                if (city.getCountry().equals(country.getCode())) {
                    System.out.println(city);
                }
            }
        });

        var cityChoiceTile = TileBuilder.create()
                .skinType(SkinType.CUSTOM)
                .prefSize(350, 300)
                .textSize(TextSize.BIGGER)
                .graphic(choiceBoxFlowPane)
                .build();
        
        // Create update button
        var updateButton = new Button("Update");

        updateButton.setOnAction(e -> System.out.println("update!"));
        
        var updateTile = TileBuilder.create()
                .skinType(SkinType.CUSTOM)
                .prefSize(350, 300)
                .textSize(TextSize.BIGGER)
                .title("Update Temperature")
                .graphic(updateButton)
                .roundedCorners(false)
                .build();        

        // Create Exit Button Tile
        var exitButton = new Button("Exit");

        exitButton.setOnAction(e -> quitApplication());
        
        var exitTile = TileBuilder.create()
                .skinType(SkinType.CUSTOM)
                .prefSize(350, 300)
                .textSize(TextSize.BIGGER)
                .title("Quit the application")
                .graphic(exitButton)
                .roundedCorners(false)
                .build();

        // Create temperature TextArea Tile
        var temperatureTextArea = new TextArea();

        temperatureTextArea.setEditable(false);

        temperatureTextArea.setStyle("-fx-control-inner-background: #2A2A2A; "
        + "-fx-text-inner-color: #1E90FF;"
        + "-fx-text-box-border: transparent;");

        temperatureTextArea.setText("Temperature/Humidity will be shown here");

        VBox textAreaVBox = new VBox(temperatureTextArea);

        var temperatureTile = TileBuilder.create()
            .skinType(SkinType.CUSTOM)
            .prefSize(350, 300)
            .textSize(TextSize.BIGGER)
            .title("Temperature/Humidity")
            .graphic(textAreaVBox)
            .build(); 
        
        // Create TextField and Choice Box tile
        var cityTextField = new TextField();

        var timeChoice = new ChoiceBox<String>();
        timeChoice.getItems().add("Daily");
        timeChoice.getItems().add("16 Days");

        var timeLabel = new Label("Choose a time duration: ");
        timeLabel.setTextFill(Color.WHITE);


        var cityTextVBox = new VBox(cityTextField, timeLabel, timeChoice);

        var cityTextTile = TileBuilder.create()
            .skinType(SkinType.CUSTOM)
            .prefSize(350, 300)
            .textSize(TextSize.BIGGER)
            .title("Choose a City")
            .graphic(cityTextVBox)
            .build(); 

        // Create Columns
        var tilesColumn1 = new VBox(clockTile, updateTile, exitTile);
        var tilesColumn2 = new VBox(cityTextTile, exitTile);
        var tilesColumn3 = new VBox(cityChoiceTile, temperatureTile);
        
        // Add to parent
        this.getChildren().add(tilesColumn1);
        this.getChildren().add(tilesColumn2);
        this.getChildren().add(tilesColumn3);
    }

    private void quitApplication() {
        Platform.exit();
    }
}