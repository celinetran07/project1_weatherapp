package com.mycompany.weatherapp;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;


public class OpenWeatherAPI {
    private String url;
    private String key;
    private HttpClient client;

    public OpenWeatherAPI() {
        url = "https://api.openweathermap.org/data/2.5/onecall?";
        key = "f493a62301c8e3306a57da557e29142b";
        client = HttpClient.newHttpClient(); 
    }

    public void getWeather(City city) throws IOException, InterruptedException {
        String lat = "lat=" + String.valueOf(city.getCoord().get("lat"));
        String lon = "&lon=" + String.valueOf(city.getCoord().get("lon"));

        URI uri = URI.create(url + lat + lon + "&exclude=minutely,hourly,alerts&appid=" + key);
        System.out.println("Requesting: " + uri.toString());

        HttpRequest request = HttpRequest.newBuilder(
            uri)
            .header("accept", "application/json")
            .build();


        HttpResponse<String> response = client.send(request, BodyHandlers.ofString());

        System.out.println(response.body());
    }
}
