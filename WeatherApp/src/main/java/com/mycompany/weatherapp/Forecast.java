package com.mycompany.weatherapp;

import java.util.Map;

public class Forecast {

    public class Alert {
        private String sender_name;
        private String event;
        private String description;

        public String getSender_name() {
            return this.sender_name;
        }

        public void setSender_name(String sender_name) {
            this.sender_name = sender_name;
        }

        public String getEvent() {
            return this.event;
        }

        public void setEvent(String event) {
            this.event = event;
        }

        public String getDescription() {
            return this.description;
        }

        public void setDescription(String description) {
            this.description = description;
        };
    }
    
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
    
    public Alert[] getAlerts(){
        return alerts; 
    }
    public void setAlerts(Alert[] alert) {
        this.alerts = alert;
    }
}
