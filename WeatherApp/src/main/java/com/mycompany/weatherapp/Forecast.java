package com.mycompany.weatherapp;

import java.util.Map;
import javafx.scene.control.Alert;

public class Forecast {
    
    public class Weather {
        private int id;
        private String icon;
        private String description;
        
        public int getId() {
            return this.id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getIcon() {
            return this.icon;
        }

        public void setIcon(String icon) {
            this.icon = icon;
        }
        
        public String getDescription() { return description; }
        public void setDescription(String value) { this.description = value; }

    }

    //current weather class
    public class CurrentTemperature {
        private double temp;
        private Weather[] weather;

        public double getTemp() {
            return this.temp;
        }

        public void setTemp(double temp) {
            this.temp = temp;
        }

        public Weather[] getWeather() {
            return this.weather;
        }

        public void setWeather(Weather[] weather) {
            this.weather = weather;
        }
    }

    //7 days tempature class
    public class DailyTemperature {
        private Map<String, Double> temp;
        private Weather[] weather;

        public Map<String, Double> getTemp() {
            return this.temp;
        }
    
        public void setTemp(Map<String, Double> temp)
        {
            this.temp = temp;
        }

        public Weather[] getWeather() {
            return this.weather;
        }

        public void setWeather(Weather[] weather) {
            this.weather = weather;
        }
    }
    

    private CurrentTemperature current;
    private DailyTemperature[] daily;
    private Alert[] alerts;
    
    public CurrentTemperature getCurrent() {
        return this.current;
    }

    public void setCurrent(CurrentTemperature current) {
        this.current = current;
    }

    public DailyTemperature[] getDaily() {
        return this.daily;
    }

    public void setDaily(DailyTemperature[] daily) {
        this.daily = daily;
    }
    
    public Alert[] getAlert(){
        return alerts; 
    }
    public void setAlert(Alert[] alert) {
        this.alerts = alert;
    }
}
