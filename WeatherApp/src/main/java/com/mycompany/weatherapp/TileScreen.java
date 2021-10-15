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
 * @author Sergio Segrera   
 * @author Caelan Witter
 * @author Celine Tran
 * Some code were taken from the example file written by Carlton Davis and modified.
 */
public class TileScreen extends VBox {
    //Create process variable
    Process process;
    //Boolean used to indicate when the thread must be stopped
    private boolean exit;
    //Creates a logger 
    private static final Logger LOGGER = Logger.getLogger(TileScreen.class.getName());

    //Dates
    private static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static SimpleDateFormat dFormat = new SimpleDateFormat("E MMMM, dd");
    private static SimpleDateFormat tFormat = new SimpleDateFormat("HH:mm:ss");

    //Global variables accessed in multiple methods
    private TextArea textAreaAlert;
    private TextArea temperatureTextArea;
    private HBox displayForcastHBox;

    //Variable for weather forecast
    private Country[] countries;
    private City[] cities;
    private OpenWeatherAPI api;

    /**
     *
     * The constructor
     * @throws java.io.IOException
     */
    public TileScreen() throws IOException {
        //Stores API in a variable
        api = new OpenWeatherAPI();

        //Loads json in try catch 
        try {
            loadJson();
        } catch (Error e) {
            System.out.println(e);
        }
        
        //Builds the screen
        this.buildScreen();

        //Create Process Builder object used to run the external command
        String cmd = "src/main/Cpp/DHT11";
        var theProcess = new ProcessBuild(cmd);
        this.process = theProcess.getProcess();

        //Call this method to get ambiant tempature
        this.getTemp();
    }

    /**
     *
     * Method that reads city and country JSON file and loads it.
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
     * Method builds the screen of GUI by calling methods to create the tiles.
     * @throws java.io.IOException  
     */
    private void buildScreen() throws IOException {
        // Call the tile methods and assign to variable
        var clockTile = configClockTile();
        var updateTile = configUpdateTile();
        var exitTile = configExitTile();
        var locationTile = configLocationTile();
        var weatherAlertTile = configWeatherAlertTile();
        var temperatureTile = configTemperatureTile();
        var forecastTile = configForecastTile();

        // Assign tiles to their respective columns 
        // First row
        var tileRow1 = new HBox(clockTile, updateTile, exitTile);
        tileRow1.setSpacing(3);
        // Second row
        var tileRow2 = new HBox(locationTile, weatherAlertTile, temperatureTile);
        tileRow2.setSpacing(3);
        // Last row
        var tileRow3 = new HBox(forecastTile);
        tileRow3.setSpacing(3);

        // Add tiles to parent HBox
        this.getChildren().add(tileRow1);
        this.getChildren().add(tileRow2);
        this.getChildren().add(tileRow3);
        this.setSpacing(3);
    }

    /**
     *
     * Method builds the clock tile.
     * @return The created clock tile
     */
    private Tile configClockTile() {
        // Define our local setting (used by the clock)
        var locale = new Locale("en", "CA");
        // Build Clock Tile
        var clockTile = TileBuilder.create()
            .skinType(SkinType.CLOCK)
            .prefSize(500, 400)
            .title("Current time")
            .dateVisible(true)
            .locale(locale)
            .running(true)
            .build();
        
        return clockTile;
    }

    /**
     *
     * Method builds the update tile.
     * @return The created update tile
     */
    private Tile configUpdateTile() {
        // Create update button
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
        // Build the update tile 
        var updateTile = TileBuilder.create()
            .skinType(SkinType.CUSTOM)
            .prefSize(500, 400)
            .textSize(TextSize.BIGGER)
            .title("Update Temperature")
            .graphic(updateButton)
            .roundedCorners(false)
            .build();

        return updateTile;
    }

    /**
     *
     * Method builds the exit tile.
     * @return The created exit tile
     */
    private Tile configExitTile() {
        //Create Exit Button 
        var exitButton = new Button("Exit");
        //When the button is clicked, calls the method that quits the application
        exitButton.setOnAction(e -> quitApplication());
        
        //Build the exit tile
        var exitTile = TileBuilder.create()
            .skinType(SkinType.CUSTOM)
            .prefSize(500, 400)
            .textSize(TextSize.BIGGER)
            .title("Quit the application")
            .graphic(exitButton)
            .roundedCorners(false)
            .build();

        return exitTile;
    }

    /**
     *
     * Method builds the location tile.
     * @return The created location tile
     */
    private Tile configLocationTile() {
        // Create TextField and Choice Box tile
        var cityTextField = new TextField();

        var cityLabel = new Label("Type a city: ");
        cityLabel.setFont(new Font("Serif", 14));
        cityLabel.setTextFill(Color.WHITE);

        var timeChoice = new ChoiceBox < String > ();
        timeChoice.getItems().add("Daily");
        timeChoice.getItems().add("7 Days");

        var timeLabel = new Label("Choose desired display method: ");
        timeLabel.setFont(new Font("Serif", 14));
        timeLabel.setTextFill(Color.WHITE);

        // Create City Choice Box Tile
        var countryComboBox = new ComboBox < Country > ();
        for (Country country: countries) {
            countryComboBox.getItems().add(country);
        }
        var choiceBoxLabel = new Label("Choose a Country: ");
        choiceBoxLabel.setTextFill(Color.WHITE);
        choiceBoxLabel.setFont(new Font("Serif", 14));

        var choiceBoxHBox = new HBox(countryComboBox);
        var choiceBoxFlowPane = new FlowPane(choiceBoxLabel, choiceBoxHBox);

        Button submitLocationBtn = new Button("Submit");
        var cityTextVBox = new VBox(choiceBoxFlowPane, cityLabel, cityTextField, timeLabel, timeChoice, submitLocationBtn);

        submitLocationBtn.setOnAction((event) -> {
            Country country = countryComboBox.getValue();
            if (country != null) {
                for (City city: this.cities) {
                    if (city.getCountry().equals(country.getCode())) {
                        if (city.getName().equals(cityTextField.getText())) {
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

                        }
                    }
                }
            } else {
                new Alert(Alert.AlertType.ERROR, "The Country field is required").showAndWait();
            }
        });

        var cityTextTile = TileBuilder.create()
            .skinType(SkinType.CUSTOM)
            .prefSize(500, 400)
            .textSize(TextSize.BIGGER)
            .title("Write City name")
            .graphic(cityTextVBox)
            .build();

        return cityTextTile;
    }

    /**
     *
     * Method creates tile for weather alerts
     * @return The created alert tile 
     */
    private Tile configWeatherAlertTile() {
        //Sets the global alert text area
        textAreaAlert = new TextArea();
        textAreaAlert.setWrapText(true);
        textAreaAlert.setEditable(false);

        //Change the background and the font color of the TextArea
        textAreaAlert.setStyle("-fx-control-inner-background: #2A2A2A; " +
            "-fx-text-inner-color: white;" +
            "-fx-text-box-border: transparent;");
        //Layout to contain the TextArea for alert message
        VBox alertVbox = new VBox(textAreaAlert);
        //The alert tile
        var alertTile = TileBuilder.create()
            .skinType(SkinType.CUSTOM)
            .prefSize(500, 400)
            .textSize(TextSize.BIGGER)
            .title("National Weather Alerts")
            .graphic(alertVbox)
            .build();

        return alertTile;
    }

    /**
     *
     * Method creates tile for ambient temperature.
     * @return The created temperature tile 
     */
    private Tile configTemperatureTile() {
        //Create tile for tempature/humidity reading
        // Create temperature TextArea Tile
        temperatureTextArea = new TextArea();
        temperatureTextArea.setEditable(false);
        temperatureTextArea.setStyle("-fx-control-inner-background: #2A2A2A; " +
            "-fx-text-inner-color: #1E90FF;" +
            "-fx-text-box-border: transparent;");

        temperatureTextArea.setText("Temperature/Humidity will \n be shown soon..");
        temperatureTextArea.setFont(new Font("Serif", 14));
        VBox textAreaVBox = new VBox(temperatureTextArea);

        var temperatureTile = TileBuilder.create()
            .skinType(SkinType.CUSTOM)
            .prefSize(500, 400)
            .textSize(TextSize.BIGGER)
            .title("Sensor Temperature/Humidity")
            .graphic(textAreaVBox)
            .build();

        return temperatureTile;
    }

    /**
     *
     * Method create tile for the forecast
     * @return The created forecast tile 
     */
    private Tile configForecastTile() {
        //Setup the tile for forecast
        displayForcastHBox = new HBox();
        VBox textAreaForecastVbox = new VBox(displayForcastHBox);
        var forecastTile = TileBuilder.create()
            .skinType(SkinType.CUSTOM)
            .minSize(500 * 3, 300)
            .textSize(TextSize.BIGGER)
            .title("Weather Forecast")
            .textColor(Color.BLACK)
            .backgroundColor(Color.ALICEBLUE)
            .titleColor(Color.BLACK)
            .graphic(textAreaForecastVbox)
            .build();
        return forecastTile;
    }

    /**
     *
     * Method create tile for weather alerts
     * @return The created alert tile 
     */
    private void displayForecast(Forecast forecast, int time) {
        if (forecast.getAlerts() == null) {
            textAreaAlert.setText("There is currently no National Weather Alerts");
        } else {
            textAreaAlert.setText(forecast.getAlerts()[0].getDescription());
        }

        if (time == 1) {
            displayCurrent(forecast);
        } else {
            displayWeekly(forecast);
        }

    }
    /**
     *
     * Method create tile for weather alerts
     * @return The created alert tile 
     */
    private void displayCurrent(Forecast forecast) {
        this.displayForcastHBox.getChildren().clear();

        createForecast(forecast.getCurrent().getTemp(),
            forecast.getCurrent().getHumidity(),
            forecast.getCurrent().getWeather()[0].getDescription(),
            forecast.getCurrent().getWeather()[0].getIcon(),
            "Current Temperature");
    }

    
    /**
     *
     * Method displays the weather for the whole week
     * @return The created alert tile 
     */
    private void displayWeekly(Forecast forecast) {
        this.displayForcastHBox.getChildren().clear();
        //Loops through all days, and create a container for each
        for (Forecast.DailyTemperature daily: forecast.getDaily()) {
            createForecast(daily.getTemp().get("day"),
                daily.getHumidity(),
                daily.getWeather()[0].getDescription(),
                daily.getWeather()[0].getIcon(),
                dFormat.format(daily.getDt()).toString());
        }
    }

     /**
     *
     * Method displays the weather for the whole week
     * @return The created alert tile 
     */
    private void createForecast(double temp, double humidity, String description, String imgId, String label) {
        // Name Label
        Label nameLabel = new Label(label);
        //Label for temperature
        Label tempLabel = new Label("Temperature: " + convertToCelsius(temp) + "C�");
        Label humidityLabel = new Label("Humidity: " + humidity + "%");

        //Label for Description
        Label descriptionLabel = new Label(description);
        descriptionLabel.setWrapText(true);

        //Image
        String imageURL = "http://openweathermap.org/img/wn/" + imgId + "@2x.png";
        ImageView imageView = new ImageView();
        imageView.setImage(new Image(imageURL, 100, 0, false, false));

        var day = new VBox();

        //Adding to the day VBox
        day.getChildren().add(nameLabel);
        day.getChildren().add(tempLabel);
        day.getChildren().add(humidityLabel);
        day.getChildren().add(descriptionLabel);
        day.getChildren().add(imageView);

        //Adding to the forecastHBox
        this.displayForcastHBox.getChildren().add(day);
    }

     /**
     *
     * Method converts temperature in Kelvin to Celsius.
     * @return The created alert tile 
     */
    private double convertToCelsius(double num) {
        return Math.round((num - 273.15) * 100.0) / 100.0;
    }

    /**
     *
     * Method converts temperature in Kelvin to Celsius.
     * @return The created alert tile 
     */
    private void getTemp() {
        //Initialize the variable that indicates when the thread must stop
        exit = false;

        //Create an anonymous subclass of Thread
        Thread thread = new Thread() {
            @Override
            public void run() {

                BufferedReader input = new BufferedReader(new InputStreamReader(process.getInputStream()));

                //String to store output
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
     * Method converts temperature in Kelvin to Celsius.
     * @return The created alert tile 
     */
    private void showTemp(String line) {
        Platform.runLater(new Runnable() {
            @Override
            public void run() {

                if (line.contains("Humidity")) {

                    //Split string at each comma 
                    String[] dataSplit = line.split(",");

                    temperatureTextArea.setText("\n\n\t " + dataSplit[0] + "\n\n" + dataSplit[1]);

                }

            }

        });
    }

    /**
     *
     *Stops the threads and close the application
     * @param outputLine the line from the joystick output 
     */
    private void quitApplication() {
        this.exit = true;
        Platform.exit();
    }
}
