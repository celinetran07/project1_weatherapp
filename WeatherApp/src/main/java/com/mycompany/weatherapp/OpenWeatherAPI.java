package com.mycompany.weatherapp;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;

import com.google.gson.Gson;

/**
 * OpenWeatherAPI is a wrapper class for the openweatherapi api
 * @author Sergio Segrera
 */
public class OpenWeatherAPI {
    private String url;
    private String key;
    private HttpClient client;
    private Gson gson;

    /**
    * Constructor of OpenWeatherAPI class
    */
    public OpenWeatherAPI() {
        url = "https://api.openweathermap.org/data/2.5/onecall?";
        key = "f493a62301c8e3306a57da557e29142b";
        client = HttpClient.newHttpClient(); 
        gson = new Gson();
    }

    
    /**
     * Gets current & daily forecast.
     * @param city City name.
     * @throws IOException 
     * @throws java.lang.InterruptedException 
     */
    public Forecast getForecast(City city) throws IOException, InterruptedException {
        System.out.println(city);
        String lat = "lat=" + String.valueOf(city.getCoord().get("lat"));
        String lon = "&lon=" + String.valueOf(city.getCoord().get("lon"));

        URI uri = URI.create(url + lat + lon + "&exclude=minutely,hourly&appid=" + key);
        System.out.println("Requesting: " + uri.toString());

        HttpRequest request = HttpRequest.newBuilder(
            uri)
            .header("accept", "application/json")
            .build();

        HttpResponse<String> response = client.send(request, BodyHandlers.ofString());

        return gson.fromJson(response.body(), Forecast.class);
    }

    // Gets the Icon url 
    public void getIcon(String icon) {

    }
}
