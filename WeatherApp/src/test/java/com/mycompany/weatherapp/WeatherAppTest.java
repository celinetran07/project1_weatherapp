package com.mycompany.weatherapp;

import java.io.IOException;
import static org.junit.Assert.assertNotNull;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;


/**
 *
 * @author Celine Tran
 * @author Caelan Whitter
 */
public class WeatherAppTest {
    
    public OpenWeatherAPI weather;
    public ProcessBuild processInstance;
    
    @BeforeEach
    void WeatherAppTest() {
        String pathAndFile = "/home/pi/Freenove_Kit/Code/C_Code/21.1.1_DHT11/DHT11";
        processInstance = new ProcessBuild(pathAndFile);
        weather = new OpenWeatherAPI();
    } 


    /**
     * Test of startProcess method, of class ProcessBuilderEx. when the path exist
     * @throws java.lang.Exception
     */
    @Test
     void testStartProcessPathExist() throws Exception {
        System.out.println("startProcessTest");
        Process result = processInstance.getProcess();
        //Check if the path exist(not null)
        assertNotNull(result);
    }
    
    
    /**
     * Test of getForecast method, of class OpenWeatherAPI
     */
    @Test
    void TestGetForecast() throws IOException, InterruptedException {
        System.out.println("Start forecastTest");
        City city = new City();
        city.setName("London");
        city.setCountry("US");
        city.setState("CA");
        
        Forecast forecast = weather.getForecast(city);
        
        assertNotNull(forecast);
        
                
    }
    
}
