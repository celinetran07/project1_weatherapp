# Raspberry Pi Weather App
##Introduction
This is a weather application using Java and the Raspberry Pi. 
It displays the weather forecast of the city specified by the user and also includes the room ambient temperature and humidity. 

##Instructions for building and setting up the project

###Build and setup curcuit
-       Follow the instructions on page 258 of the Tutorial.pdf file to connect the circuit
-     	Power on the Rasberry Pi
-     	Open the terminal and run following code:
            cd ~/Freenove_Kit/Code/C_Code/21.1.1_DHT11
     	    gcc DHT.cpp DHT11.cpp -o DHT11 –lwiringPi
            sudo ./DHT11

The circuit is properly set up if the terminal outputs the ambient temperature and humidity of the room.

###Setup to run the project
- Open the Rasberry PI terminal.
-     Cd to the directory where you want to store the project.
-     Clone the repository by running the following code:
        git clone https://gitlab.com/celine_tran/project1_weatherapp.git
-     Cd to the folder named project1_weatherapp.
-     Open the NetBeans application.
-     Inside the application, click on:
        File > Open Project > project1_weatherapp
-     Run the application by clicking on the green play button at the top of the file.

