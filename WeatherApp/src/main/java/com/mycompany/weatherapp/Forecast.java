package com.mycompany.weatherapp;

import java.util.Map;

public class Forecast {
    public class Weather {
        private int id;
        private String icon;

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

    }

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
}
