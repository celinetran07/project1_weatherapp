package com.mycompany.weatherapp;

/**
 *
 * @author Sergio Segrera
 */
public class Country {
    private String Code;
    private String Name;

    public String getCode() {
        return this.Code;
    }

    public void setCode(String code) {
        this.Code = code;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String name) {
        this.Name = name;
    }

    @Override
    public String toString() {
        return this.Name + ": " + this.Code;
    }

}
