package com.mycompany.weatherapp;

import java.io.IOException;

/**
 *
 * @author Caelan Whitter
 * Code inspired by example code of Carlton Davis.
 */
public class ProcessBuild {
    
    private final ProcessBuilder builder;
    
     /**
      * 
     * The constructor to execute Python command takes a String
     * @param file File being processed.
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