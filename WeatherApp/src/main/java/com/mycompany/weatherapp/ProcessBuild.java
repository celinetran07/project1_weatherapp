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
     

    public ProcessBuild(String file) {
        this.builder = new ProcessBuilder();
        this.builder.command(file);
     }
    
    
    public Process getProcess() throws IOException {
        var process = this.builder.start(); 
        return process;
    }
}