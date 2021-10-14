module com.mycompany.weatherapp {
    requires transitive javafx.controls;
    requires eu.hansolo.tilesfx;
    requires java.sql;
    requires java.net.http;
    requires com.google.gson;

    exports com.mycompany.weatherapp;
}