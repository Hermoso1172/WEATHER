package com.example;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

import org.json.JSONObject;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter city name: ");
        String city = input.nextLine();  // user types the city

        // Replace with your OpenWeatherMap API key
        String apiKey = "38da3fec1a834df9a9549e5f98d0bb5e"; 
        String urlString = "https://api.openweathermap.org/data/2.5/weather?q=" 
                           + city + "&units=metric&appid=" + apiKey;

        try {
            // Connect to the API
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            // Read the response
            InputStream is = conn.getInputStream();
            Scanner scanner = new Scanner(is);
            StringBuilder response = new StringBuilder();
            while (scanner.hasNext()) {
                response.append(scanner.nextLine());
            }
            scanner.close();

            // Parse JSON
            JSONObject json = new JSONObject(response.toString());
            double temp = json.getJSONObject("main").getDouble("temp");
            int humidity = json.getJSONObject("main").getInt("humidity");
            String condition = json.getJSONArray("weather").getJSONObject(0).getString("description");

            // Output results
            System.out.println("\nWeather Information for " + city + ":");
            System.out.println("Temperature: " + temp + "°C");
            System.out.println("Humidity: " + humidity + "%");
            System.out.println("Condition: " + condition);

        } catch (Exception e) {
            System.out.println("Error: Could not retrieve weather information. Make sure the city is correct.");
            // e.printStackTrace();  // uncomment for debugging
        }

        input.close();
    }
}
