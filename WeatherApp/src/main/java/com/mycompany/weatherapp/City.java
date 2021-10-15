package com.mycompany.weatherapp;

import java.util.Map;

/**
 *
 * @author Sergio Segrera
 */
public class City {
    private int id;
    private String name;
    private String state;
    private String country;
    private Map<String, Double> coord;

    @Override
    public String toString() {
        return this.name + ", " + this.state + " " + this.country;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getState() {
        return this.state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return this.country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Map<String, Double> getCoord() {
		return this.coord;
	}

    public void setCoord(Map<String, Double> coord)
    {
		this.coord = coord;
	}

}
