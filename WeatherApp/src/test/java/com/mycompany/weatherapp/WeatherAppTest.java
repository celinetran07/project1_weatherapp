/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.weatherapp;

import org.junit.After;
import org.junit.AfterClass;
import static org.junit.Assert.assertNotNull;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 *
 * @author pi
 */
public class WeatherAppTest {
    
    public ProcessBuild processInstance;
    
    //Constructor for the test class
    public WeatherAppTest() {
        String pathAndFile = "/home/pi/Freenove_Kit/Code/C_Code/21.1.1_DHT11/DHT11";
        processInstance = new ProcessBuild(pathAndFile);
    } 
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of startProcess method, of class ProcessBuilderEx. when the path exist
     * @throws java.lang.Exception
     */
    @Test
    public void testStartProcessPathExist() throws Exception {
        System.out.println("startProcess");
        Process result = processInstance.getProcess();
        //Check if the path exist(not null)
        assertNotNull(result);
    }
    
}
