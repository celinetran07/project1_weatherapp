/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.weatherapp;

import java.io.IOException;

/**
 *
 * @author Caelan Whitter
 */
public class ProcessBuild {
    
    private final ProcessBuilder builder;
    
     /**
     * The constructor to execute Python command takes a String
     */
    public ProcessBuild(String file) {
        this.builder = new ProcessBuilder();
        this.builder.command(file);
     }
    
    /**
     * Start the process and get the output
     * @return the process
     * @throws java.io.IOException 
     */
    public Process getProcess() throws IOException {
        var process = this.builder.start(); 
        return process;
    }
}