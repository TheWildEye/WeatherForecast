package model;

import java.sql.Timestamp;

public class WeatherData {
    private int id; 
    private String city;
    private double temperature;
    private String description;
    private Timestamp datetime;

    public WeatherData() {}

    public WeatherData(String city, double temperature, String description, Timestamp datetime) {
        this.city = city;
        this.temperature = temperature;
        this.description = description;
        this.datetime = datetime;
    }

    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }

    public double getTemperature() {
        return temperature;
    }
    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public Timestamp getDatetime() {
        return datetime;
    }
    public void setDatetime(Timestamp datetime) {
        this.datetime = datetime;
    }
}
