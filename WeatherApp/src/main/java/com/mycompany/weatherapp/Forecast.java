package com.mycompany.weatherapp;

import java.util.Map;
import java.util.Date;

/**
 *
 * @author Sergio Segrera
 */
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
        private double feels_like;
        private double wind_speed;
 
        private long sunrise;
        private long sunset;
        private double humidity;
        private Weather[] weather;
        
        
        public double getWind_speed() {
            return this.wind_speed;
        }

        public void setWind_speed(double wind_speed) {
            this.wind_speed = wind_speed;
        }

        public double getFeels_like() {
            return this.feels_like;
        }

        public void setFeels_like(double feels_like) {
            this.feels_like = feels_like;
        }

 
        public double getHumidity() {
            return this.humidity;
        }

        public void setHumidity(double humidity) {
            this.humidity = humidity;
        }

        public Date getSunrise() {
            return new Date(this.sunrise * 1000L);
        }

        public void setSunrise(long sunrise) {
            this.sunrise = sunrise;
        }

        public Date getSunset() {
            return new Date(this.sunset * 1000L);
        }

        public void setSunset(long sunset) {
            this.sunset = sunset;
        }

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
        private Map<String, Double> feels_like;
        private double wind_speed;
        private long dt;
        private long sunset;
        private long sunrise;
        private double humidity;
        private Weather[] weather;

        public double getWind_speed() {
            return this.wind_speed;
        }

        public void setWind_speed(double wind_speed) {
            this.wind_speed = wind_speed;
        }

 
        public Date getDt() {
            return new Date(dt * 1000L);
        }

        public void setDt(long dt) {
            this.dt = dt;
        }

        public Date getSunset() {
            return new Date(sunset * 1000L);
        }

        public void setSunset(long sunset) {
            this.sunset = sunset;
        }

        public Date getSunrise() {
            return new Date(sunrise * 1000L);
        }

        public void setSunrise(long sunrise) {
            this.sunrise = sunrise;
        }

        public double getHumidity() {
            return this.humidity;
        }

        public void setHumidity(double humidity) {
            this.humidity = humidity;
        }

        public Map<String, Double> getTemp() {
            return this.temp;
        }
    
        public void setTemp(Map<String, Double> temp)
        {
            this.temp = temp;
        }

        public Map<String, Double> getFeels_like() {
            return this.feels_like;
        }
    
        public void setFeels_like(Map<String, Double> feels_like) {
            this.feels_like = feels_like;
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
