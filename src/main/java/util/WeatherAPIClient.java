package util;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import model.WeatherData;
import java.sql.Timestamp;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class WeatherAPIClient {

    private static final String API_KEY = "YOUR API KEY HERE";
    
    public static WeatherData getWeatherData(String city) throws Exception {
        String urlString = "http://api.openweathermap.org/data/2.5/weather?q=" 
                           + city + "&appid=" + API_KEY + "&units=metric";
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        
        conn.setRequestMethod("GET");
        int responseCode = conn.getResponseCode();
        if(responseCode != 200) {
            throw new Exception("Failed to get weather data. HTTP response code: " + responseCode);
        }
        
        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        String inputLine;
        StringBuilder response = new StringBuilder();
        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();

        
        System.out.println("JSON Response: " + response.toString());
        
        
        JsonObject jsonObject = JsonParser.parseString(response.toString()).getAsJsonObject();
        
        
        if (!jsonObject.has("main") || !jsonObject.has("weather")) {
            throw new Exception("Unexpected JSON structure: " + jsonObject.toString());
        }
        
        double temperature = jsonObject.getAsJsonObject("main").get("temp").getAsDouble();
        String description = jsonObject.getAsJsonArray("weather")
                              .get(0).getAsJsonObject()
                              .get("description").getAsString();
        
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        
        return new WeatherData(city, temperature, description, timestamp);
    }
}
