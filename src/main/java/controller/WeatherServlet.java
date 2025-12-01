package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.WeatherData;
import util.DBConnection;
import util.WeatherAPIClient;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WeatherServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String city = request.getParameter("city");
        WeatherData weatherData = null;
        try {
            // Get weather data from API
            weatherData = WeatherAPIClient.getWeatherData(city);
            
            
            insertWeatherData(weatherData);
            
            
            List<WeatherData> historyList = getWeatherHistory();
            
            
            request.setAttribute("weatherData", weatherData);
            request.setAttribute("history", historyList);
            
            RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
            rd.forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error: " + e.getMessage());
            RequestDispatcher rd = request.getRequestDispatcher("index.html");
            rd.forward(request, response);
        }
    }
    
    private void insertWeatherData(WeatherData data) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = util.DBConnection.getConnection();
            String query = "INSERT INTO weather_history (city, temperature, description, datetime) VALUES (?, ?, ?, ?)";
            ps = con.prepareStatement(query);
            ps.setString(1, data.getCity());
            ps.setDouble(2, data.getTemperature());
            ps.setString(3, data.getDescription());
            ps.setTimestamp(4, data.getDatetime());
            ps.executeUpdate();
        } catch(Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if(ps != null) ps.close();
                if(con != null) con.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    private List<WeatherData> getWeatherHistory() {
        List<WeatherData> list = new ArrayList<>();
        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            con = util.DBConnection.getConnection();
            String query = "SELECT id, city, temperature, description, datetime FROM weather_history ORDER BY id DESC";
            stmt = con.createStatement();
            rs = stmt.executeQuery(query);
            while(rs.next()){
                WeatherData data = new WeatherData();
                data.setId(rs.getInt("id"));
                data.setCity(rs.getString("city"));
                data.setTemperature(rs.getDouble("temperature"));
                data.setDescription(rs.getString("description"));
                data.setDatetime(rs.getTimestamp("datetime"));
                list.add(data);
            }
        } catch(Exception e){
            e.printStackTrace();
        } finally {
            try{
                if(rs != null) rs.close();
                if(stmt != null) stmt.close();
                if(con != null) con.close();
            } catch(SQLException ex){
                ex.printStackTrace();
            }
        }
        return list;
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doPost(request, response);
    }
}
