<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="model.WeatherData" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Weather Result</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <div class="sun-container">
        <h1>Weather Forecast</h1>
        <%
            WeatherData currentWeather = (WeatherData) request.getAttribute("weatherData");
            if (currentWeather != null) {
        %>
            <p>City: <%= currentWeather.getCity() %></p>
            <p>Temperature: <%= currentWeather.getTemperature() %> &#8451;</p>
            <p>Description: <%= currentWeather.getDescription() %></p>
            <p>Date/Time: <%= currentWeather.getDatetime() %></p>
        <%
            } else {
        %>
            <p>No weather data available.</p>
        <%
            }
        %>
        <a href="index.html" class="btn">Search Again</a>
    </div>
</body>
</html>
