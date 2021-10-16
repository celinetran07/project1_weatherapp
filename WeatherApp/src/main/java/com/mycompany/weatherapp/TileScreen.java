package com.mycompany.weatherapp;


import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;
import com.google.gson.Gson;
import com.mycompany.weatherapp.Forecast.DailyTemperature;
import eu.hansolo.tilesfx.Tile;
import eu.hansolo.tilesfx.TileBuilder;
import eu.hansolo.tilesfx.Tile.SkinType;
import eu.hansolo.tilesfx.Tile.TextSize;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.text.Normalizer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javafx.application.Platform;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

/**
 * 
 * Class to Create the project GUI with the help of TilesFX library
 * 
 * @author Sergio Segrera   
 * @author Caelan Witter
 * @author Celine Tran
 * Some code were taken from the example code written by Carlton Davis and modified.
 */
public class TileScreen extends VBox {
    // Create process variable
    Process process;
    // Boolean used to indicate when the thread must be stopped
    private boolean exit;
    // Creates a logger 
    private static final Logger LOGGER = Logger.getLogger(TileScreen.class.getName());

    // Dates
    private static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static SimpleDateFormat dFormat = new SimpleDateFormat("E MMMM, dd");
    private static SimpleDateFormat tFormat = new SimpleDateFormat("HH:mm:ss");

    // Global variables accessed in multiple methods
    private TextArea textAreaAlert;
    private TextArea temperatureTextArea;
    private HBox displayForcastHBox;

    // Variable for weather forecast
    private Country[] countries;
    private City[] cities;
    private OpenWeatherAPI api;

    //Provides default size for the width and height of tiles
    private final int width = 800;
    private final int height = 400;
    
    
    /**
     *
     * Constructor for the TileScreen class.
     * 
     * @throws java.io.IOException
     */
    public TileScreen() throws IOException {
        // Stores API in a variable
        api = new OpenWeatherAPI();

        // Loads json in try catch 
        try {
            loadJson();
        } catch (Error e) {
            System.out.println(e);
        }
        
        // Builds the screen
        this.buildScreen();

        // Creates Process Builder object used to run the external command
        String cmd = "src/main/Cpp/DHT11";
        var theProcess = new ProcessBuild(cmd);
        this.process = theProcess.getProcess();

        // Calls this method to get ambiant tempature
        this.getTemp();
    }

    /**
     *
     * Reads city and country JSON files and assigns them to previously created variables.
     * 
     * @throws java.io.FileNotFoundException  
     */
    private void loadJson() throws FileNotFoundException {
        Gson gson = new Gson();

        BufferedReader bufferedReader = new BufferedReader(new FileReader("./src/main/json/countries.json"));
        this.countries = gson.fromJson(bufferedReader, Country[].class);

        bufferedReader = new BufferedReader(new FileReader("./src/main/json/cities.json"));
        this.cities = gson.fromJson(bufferedReader, City[].class);
    }

    /**
     *
     * Builds the screen of GUI by calling methods to create the tiles.
     * 
     * @throws java.io.IOException  
     */
    private void buildScreen() throws IOException {
        // Calls the tile methods and assign to variable
        var clockTile = configClockTile();
        var updateTile = configUpdateTile();
        var exitTile = configExitTile();
        var locationTile = configLocationTile();
        var weatherAlertTile = configWeatherAlertTile();
        var temperatureTile = configTemperatureTile();
        var forecastTile = configForecastTile();

        // Assigns tiles to their respective columns 
        // First row
        var tileRow1 = new HBox(clockTile, updateTile, exitTile);
        tileRow1.setSpacing(3);
        // Second row
        var tileRow2 = new HBox(locationTile, weatherAlertTile, temperatureTile);
        tileRow2.setSpacing(3);
        // Last row
        var tileRow3 = new HBox(forecastTile);
        tileRow3.setSpacing(3);

        // Adds tiles to parent HBox
        this.getChildren().add(tileRow1);
        this.getChildren().add(tileRow2);
        this.getChildren().add(tileRow3);
        this.setSpacing(3);
    }

    /**
     *
     * Builds the clock tile.
     * It displays the current time and date.
     * 
     * @return The created clock tile.
     */
    private Tile configClockTile() {
        // Defines our local setting (used by the clock)
        var locale = new Locale("en", "CA");
        
        // Builds Clock Tile
        var clockTile = TileBuilder.create()
            .skinType(SkinType.CLOCK)
            .prefSize(width, height)
            .title("Current time")
            .dateVisible(true)
            .locale(locale)
            .running(true)
            .build();
        
        return clockTile;
    }

    /**
     *
     * Builds the update tile.
     * It allows weather forecast as well as ambient temperature and humidity data to be updated.
     * 
     * @return The created update tile.
     */
    private Tile configUpdateTile() {
        // Creates update button
        var updateButton = new Button("Update");
        // Listens to button click to updates the tempature and forcast when update button 
        updateButton.setOnAction(e -> {
            var updateDataObj = new UpdateScene();
            try {
                updateDataObj.updateOutput();
            } catch (IOException ex) {
                Logger.getLogger(TileScreen.class.getName()).log(Level.SEVERE, null, ex);
            }
        });
        // Builds the update tile 
        var updateTile = TileBuilder.create()
            .skinType(SkinType.CUSTOM)
            .prefSize(width, height)
            .textSize(TextSize.BIGGER)
            .title("Update Temperature")
            .graphic(updateButton)
            .build();

        return updateTile;
    }

    /**
     *
     * Builds the exit tile.
     * This include an Exit button, which when pressed, the application should stop all running threads, 
     * close all input streams, and call Platform.exit() to exit the application.
     * 
     * @return The created exit tile
     */
    private Tile configExitTile() {
        // Creates Exit Button 
        var exitButton = new Button("Exit");
        // When the button is clicked, calls the method that quits the application
        exitButton.setOnAction(e -> quitApplication());
        
        // Builds the exit tile
        var exitTile = TileBuilder.create()
            .skinType(SkinType.CUSTOM)
            .prefSize(width, height)
            .textSize(TextSize.BIGGER)
            .title("Quit the application")
            .graphic(exitButton)
            .build();

        return exitTile;
    }

    /**
     *
     * Builds the location tile.
     * 
     * @return The created location tile
     */
    private Tile configLocationTile() {
        // Create City label
        var cityLabel = new Label("Type a city: ");
        cityLabel.setFont(new Font("Serif", 14));
        cityLabel.setTextFill(Color.WHITE);
        
        // City user input
        var cityTextField = new TextField();
        
        // Creates City Choice Box Tile
        var countryComboBox = new ComboBox < City > ();
        var choiceBoxLabel = new Label("Pick from matching result(s): ");
        choiceBoxLabel.setTextFill(Color.WHITE);
        choiceBoxLabel.setFont(new Font("Serif", 14));
        
        // Submit button for city
        var submitCityButton = new Button("Search");
        submitCityButton.setOnAction((event) -> {
            countryComboBox.getSelectionModel().clearSelection();
            countryComboBox.getItems().clear();
            
            // Normalize the city input
            var cityName = cityTextField.getText().toLowerCase();
            for (City city : this.cities) {
                if (cityName.equals(city.getName().toLowerCase())) {
                    countryComboBox.getItems().add(city);
                }
            }
        });
        // Groups the input field and submit button together.
        var cityInputHbox = new HBox(cityTextField, submitCityButton);
        // Groups label and cityInputHBox together.
        var cityHBox = new VBox(cityLabel,cityInputHbox);
        // Time label
        var timeLabel = new Label("Choose desired display method: ");
        timeLabel.setFont(new Font("Serif", 14));
        timeLabel.setTextFill(Color.WHITE);
        // Time choice
        var timeChoice = new ChoiceBox < String > ();
        timeChoice.getItems().add("Daily");
        timeChoice.getItems().add("7 Days");
        // Groups time section together
        var timeVBox = new VBox(timeLabel,timeChoice);
        
        var choiceBoxHBox = new HBox(countryComboBox);
        var countryFlowPane = new FlowPane(choiceBoxLabel, choiceBoxHBox);
        
        Button submitLocationBtn = new Button("Submit");
        
        // Groups all elemets into a VBox layout
        var cityTextVBox = new VBox(cityHBox, countryFlowPane,timeVBox, submitLocationBtn);
        cityTextVBox.setSpacing(10);
        
        // Event listner for submit button.
        // Checks for errors and gets the forecast if everything is correct
        submitLocationBtn.setOnAction((event) -> {
            City city = countryComboBox.getValue();
            if (city != null) {
                Forecast forecast = null;
                try {
                    forecast = api.getForecast(city);
                } catch (Exception e) {
                    e.printStackTrace();
                    new Alert(Alert.AlertType.ERROR, "There was an error retrieving data from the API").showAndWait();
                }

                if (forecast != null) {
                    if (timeChoice.getValue() == null) {
                        new Alert(Alert.AlertType.ERROR, "The duration field is required").showAndWait();
                    } else if (timeChoice.getValue().equals("Daily")) {
                        displayForecast(forecast, 1);
                    } else {
                        displayForecast(forecast, 2);
                    }
                }
                // Alert pop up if error occurs
            } else {
                new Alert(Alert.AlertType.ERROR, "The Country field is required").showAndWait();
            }
        });

        // Builds the location tile
        var cityTextTile = TileBuilder.create()
            .skinType(SkinType.CUSTOM)
            .prefSize(width, height)
            .textSize(TextSize.BIGGER)
            .title("City Weather")
            .graphic(cityTextVBox)
            .build();

        return cityTextTile;
    }

    /**
     *
     * Creates tile for weather alerts.
     * It warns the user of weather issues in a city
     * 
     * @return The created alert tile 
     */
    private Tile configWeatherAlertTile() {
        // Configures the alert text area
        textAreaAlert = new TextArea();
        //textAreaAlert.setWrapText(true);
        textAreaAlert.setEditable(false);

        // Changes the background and the font color of the TextArea
        textAreaAlert.setStyle("-fx-control-inner-background: #2A2A2A; " +
            "-fx-text-inner-color: white;" +
            "-fx-text-box-border: transparent;");
        
        // Layout to contain the TextArea for alert message
        VBox alertVbox = new VBox(textAreaAlert);
        
        // Builds alert tile
        var alertTile = TileBuilder.create()
            .skinType(SkinType.CUSTOM)
            .prefSize(width, height)
            .textSize(TextSize.BIGGER)
            .title("National Weather Alerts")
            .graphic(alertVbox)
            .build();
        
        return alertTile;
    }

    /**
     *
     * Creates the ambient temperature and humidity tile.
     * Contains data from the Raspberry pi output.
     * 
     * @return The created temperature tile 
     */
    private Tile configTemperatureTile() {
        // Creates temperature TextArea Tile
        temperatureTextArea = new TextArea();
        
        // Configures the tile and sets its style
        temperatureTextArea.setEditable(false);
        temperatureTextArea.setText("Temperature/Humidity will \n be shown soon..");
        temperatureTextArea.setFont(new Font("Serif", 14));
        temperatureTextArea.setStyle("-fx-control-inner-background: #2A2A2A; " +
            "-fx-text-inner-color: #1E90FF;" +
            "-fx-text-box-border: transparent;");
        
        // Layout to contain the TextArea for temperature message
        VBox textAreaVBox = new VBox(temperatureTextArea);
        
        // Builds the temperature tile
        var temperatureTile = TileBuilder.create()
            .skinType(SkinType.CUSTOM)
            .prefSize(width, height)
            .textSize(TextSize.BIGGER)
            .title("Sensor Temperature/Humidity")
            .graphic(textAreaVBox)
            .build();

        return temperatureTile;
    }

    /**
     *
     * Creates the forecast tile.
     * It is where the weather forecast information will be displayed.
     * 
     * @return The created forecast tile 
     */
    private Tile configForecastTile() {
        // Layout for the forecacast text area
        displayForcastHBox = new HBox();
        VBox textAreaForecastVbox = new VBox(displayForcastHBox);
        
        // Builds the forecast tile.
        var forecastTile = TileBuilder.create()
            .skinType(SkinType.CUSTOM)
            .minSize(width * 3, height-50)
            .textSize(TextSize.BIGGER)
            .title("Weather Forecast")
            .textColor(Color.BLACK)
            .backgroundColor(Color.LIGHTGREEN)
            .titleColor(Color.BLACK)
            .graphic(textAreaForecastVbox)
            .build();
        
        return forecastTile;
    }

    /**
     *
     * Checks for alerts and displays forecast to the tile by calling helper methods.
     * 
     * @param forecast The forecast object. 
     * @param time The display options. Either weekly or daily.
     */
    private void displayForecast(Forecast forecast, int time) {
        // Checks for alert and sets the text area appropriately
        if (forecast.getAlerts() == null) {
            textAreaAlert.setText("There is currently no National Weather Alerts");
        } else {
            textAreaAlert.setText(forecast.getAlerts()[0].getDescription());
        }
        
        // Calls methods that displays forecast according to passed in time variable
        if (time == 1) {
            displayCurrent(forecast);
        } else {
            displayWeekly(forecast);
        }

    }
    /**
     *
     * Displays the current weather forecast.
     * 
     * @param forecast The forecast object. 
     */
    private void displayCurrent(Forecast forecast) {
        this.displayForcastHBox.getChildren().clear();
        
        // Creates a container for the current day 
        createForecast(forecast.getCurrent().getTemp(),
            forecast.getCurrent().getFeels_like(),
            forecast.getCurrent().getHumidity(),
            forecast.getCurrent().getWeather()[0].getDescription(),
            forecast.getCurrent().getWeather()[0].getIcon(),
            "Current Temperature",
            forecast.getCurrent().getWind_speed(),
            forecast.getCurrent().getSunrise(),
            forecast.getCurrent().getSunset());
    }

    
    /**
     *
     * Displays the weather forecast of the whole week.
     * 
     * @param forecast The forecast object.
     */
    private void displayWeekly(Forecast forecast) {
        this.displayForcastHBox.getChildren().clear();
        
        // Loops through everyday of the week and creates a container for each of them
        for (Forecast.DailyTemperature daily: forecast.getDaily()) {
            createForecast(daily.getTemp().get("day"),
                daily.getFeels_like().get("day"),
                daily.getHumidity(),
                daily.getWeather()[0].getDescription(),
                daily.getWeather()[0].getIcon(),
                dFormat.format(daily.getDt()).toString(),
                daily.getWind_speed(),
                daily.getSunrise(),
                daily.getSunset());
        }
    }

     /**
     *
     * Creates the weather forecast using the passed in parameters.
     * 
     * @param temp Weather temperature.
     * @param feels_like Feels like temperature.
     * @param humidity Weather humidity.
     * @param description Description of the weather.
     * @param imgId Image icon corresponding to its forecast.
     * @param label Weather name label.
     * @param wind wind speed label.
     * @param sunrise sunrise label.
     * @param sunset susnset label.
     */
    private void createForecast(double temp, double feels_like, double humidity, String description, String imgId, String label, double wind, Date sunrise, Date sunset) {
        // Name Labels for each parameter
        Label nameLabel = new Label(label);
        Label tempLabel = new Label("Temperature: " + convertToCelsius(temp) + "C°");
        Label feelsLikeLabel = new Label("Feels like: " + convertToCelsius(temp) + "C°");
        Label humidityLabel = new Label("Humidity: " + humidity + "%");
        Label descriptionLabel = new Label(description);
        Label windSpeedlabel = new Label("Wind: " + wind + " m/s");
        Label sunriseLabel = new Label("Sunrise: " + tFormat.format(sunrise));
        Label sunsetLabel = new Label("Sunset: " + tFormat.format(sunset));
        
        
        descriptionLabel.setWrapText(true);

        // Image configuration
        String imageURL = "http://openweathermap.org/img/wn/" + imgId + "@2x.png";
        ImageView imageView = new ImageView();
        imageView.setImage(new Image(imageURL, 100, 0, false, false));

        var dayBox = new VBox();
        
        // Styling
        dayBox.setAlignment(Pos.CENTER);
        dayBox.setPrefWidth(300);
        dayBox.setPrefHeight(450);
        dayBox.setStyle("-fx-border-insets: 5;"
                + "-fx-border-radius: 5;"
                + "-fx-border-color: #999999;");
        
        // Adds labels to VBox layout
        dayBox.getChildren().add(imageView);
        dayBox.getChildren().add(nameLabel);
        dayBox.getChildren().add(tempLabel);
        dayBox.getChildren().add(feelsLikeLabel);
        dayBox.getChildren().add(humidityLabel);
        dayBox.getChildren().add(descriptionLabel);
        dayBox.getChildren().add(windSpeedlabel);
        dayBox.getChildren().add(sunriseLabel);
        dayBox.getChildren().add(sunsetLabel);
        

        //
        this.displayForcastHBox.getChildren().add(dayBox);
    }

     /**
     *
     * Converts temperature in Kelvin to Celsius.
     * 
     * @param temp The temperature in Kelvin.
     */
    private double convertToCelsius(double temp) {
        return Math.round((temp - 273.15) * 100.0) / 100.0;
    }

    /**
     *
     * Reads the ambient temperature output and print it to the tile after normalization.
     */
    private void getTemp() {
        // Initialize the variable that indicates when the thread must stop
        exit = false;

        // Create an anonymous subclass of Thread
        Thread thread = new Thread() {
            @Override
            public void run() {

                BufferedReader input = new BufferedReader(new InputStreamReader(process.getInputStream()));

                // String to store output
                String line = null;
                int count = 1;
                try {

                    System.out.println("Temperature will show soon");

                    while ((line = input.readLine()) != null && exit != true) {

                        String newLine = Normalizer.normalize(line, Normalizer.Form.NFKC);

                        Pattern pattern = Pattern.compile("^[A-Za-z0-9_/%/./*,\\s+]*$");

                        Matcher matcher = pattern.matcher(newLine);

                        if (matcher.find() && count >= 4) {

                            showTemp(newLine);
                        }

                        count++;
                    }

                    if (exit == true) {
                        input.close();
                    }

                } catch (IOException ex) {
                    Logger.getLogger(TileScreen.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        };
        thread.start();
    }
    
    
    /**
     *
     * Displays the temperature and humidity readings to the its specified tile.
     * 
     * @param line Line from the ambient temperature and humidity readings.
     */
    private void showTemp(String line) {
        Platform.runLater(new Runnable() {
            
            @Override
            public void run() {
                // Checks if the line contains the word "Humidity" and splits it
                if (line.contains("Humidity")) {

                    // Split string at each comma 
                    String[] dataSplit = line.split(",");
                    temperatureTextArea.setText("\n\n\t " + dataSplit[0] + "\n\n" + dataSplit[1]);
                }
            }
        });
    }

    /**
     *
     * Stops the threads and close the application.
     */
    private void quitApplication() {
        this.exit = true;
        Platform.exit();
    }
}
