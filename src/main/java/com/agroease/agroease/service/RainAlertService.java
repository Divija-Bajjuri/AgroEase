package com.agroease.agroease.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class RainAlertService {

    @Value("${openweather.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();


    public Map<String, Object> getWeatherByLatLon(double lat, double lon) {

        try {

            String url =
                    "https://api.openweathermap.org/data/2.5/weather?lat="
                            + lat
                            + "&lon="
                            + lon
                            + "&units=metric&appid="
                            + apiKey;

            return restTemplate.getForObject(url, Map.class);

        } catch (Exception e) {

            System.out.println("Weather API error: " + e.getMessage());
            return null;
        }
    }


    public boolean isRainExpected(Map<String, Object> weatherData) {

        if (weatherData == null) {
            return false;
        }

        try {

            if (weatherData.containsKey("rain")) {
                return true;
            }

            List<Map<String, Object>> weatherList =
                    (List<Map<String, Object>>) weatherData.get("weather");

            if (weatherList != null && !weatherList.isEmpty()) {

                String main =
                        weatherList.get(0).get("main").toString().toLowerCase();

                return main.contains("rain")
                        || main.contains("drizzle")
                        || main.contains("thunderstorm");
            }

        } catch (Exception e) {

            System.out.println("Rain detection error: " + e.getMessage());
        }

        return false;
    }
}
/*package com.agroease.agroease.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

@Service
public class RainAlertService {

    @Value("${openweather.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();


    // 1️⃣ Get latitude & longitude from place
    public Map<String, Object> getLatLonFromPlace(String place) {

        try {

            String encodedPlace = URLEncoder.encode(place, StandardCharsets.UTF_8);

            String geoUrl =
                    "https://api.openweathermap.org/geo/1.0/direct?q="
                            + encodedPlace
                            + "&limit=1&appid=" + apiKey;

            List<Map<String, Object>> geoResponse =
                    restTemplate.getForObject(geoUrl, List.class);

            if (geoResponse == null || geoResponse.isEmpty()) {
                return null;
            }

            return geoResponse.get(0);

        } catch (Exception e) {
            System.out.println("Geocoding error: " + e.getMessage());
            return null;
        }
    }


    // 2️⃣ Get weather using latitude & longitude
    public Map<String, Object> getWeatherByLatLon(double lat, double lon) {

        try {

            String weatherUrl =
                    "https://api.openweathermap.org/data/2.5/weather?lat="
                            + lat
                            + "&lon="
                            + lon
                            + "&units=metric&appid=" + apiKey;

            return restTemplate.getForObject(weatherUrl, Map.class);

        } catch (Exception e) {
            System.out.println("Weather fetch error (lat/lon): " + e.getMessage());
            return null;
        }
    }


    // 3️⃣ Get weather directly using city name
    public Map<String, Object> getWeatherByCity(String city) {

        try {

            String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);

            String weatherUrl =
                    "https://api.openweathermap.org/data/2.5/weather?q="
                            + encodedCity
                            + "&units=metric&appid=" + apiKey;

            return restTemplate.getForObject(weatherUrl, Map.class);

        } catch (Exception e) {
            System.out.println("Weather fetch error (city): " + e.getMessage());
            return null;
        }
    }


    // 4️⃣ Detect if rain is expected
    public boolean isRainExpected(Map<String, Object> weatherData) {

        if (weatherData == null) {
            return false;
        }

        try {

            // If rain field exists
            if (weatherData.containsKey("rain")) {
                return true;
            }

            // Check weather condition description
            List<Map<String, Object>> weatherList =
                    (List<Map<String, Object>>) weatherData.get("weather");

            if (weatherList != null && !weatherList.isEmpty()) {

                String main =
                        weatherList.get(0).get("main").toString().toLowerCase();

                return main.contains("rain")
                        || main.contains("drizzle")
                        || main.contains("thunderstorm");
            }

        } catch (Exception e) {
            System.out.println("Rain detection error: " + e.getMessage());
        }

        return false;
    }
}*/
/*package com.agroease.agroease.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

@Service
public class RainAlertService {

    @Value("${openweather.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    // 1️⃣ Get lat/lon from OpenWeather Geocoding API
    public Map<String, Object> getLatLonFromPlace(String place) {

        try {

            String encodedPlace = URLEncoder.encode(place, StandardCharsets.UTF_8);

            String geoUrl = "https://api.openweathermap.org/geo/1.0/direct?q="
                    + encodedPlace
                    + "&limit=1&appid=" + apiKey;

            List<Map<String, Object>> geoResponse =
                    restTemplate.getForObject(geoUrl, List.class);

            if (geoResponse == null || geoResponse.isEmpty()) {
                return null;
            }

            return geoResponse.get(0);

        } catch (Exception e) {
            return null;
        }
    }

    // 2️⃣ Get weather using latitude & longitude
    public Map<String, Object> getWeatherByLatLon(double lat, double lon) {

        try {

            String weatherUrl =
                    "https://api.openweathermap.org/data/2.5/weather?lat="
                            + lat
                            + "&lon="
                            + lon
                            + "&units=metric&appid=" + apiKey;

            return restTemplate.getForObject(weatherUrl, Map.class);

        } catch (Exception e) {
            return null;
        }
    }

    // 3️⃣ Get weather using city/district name
    public Map<String, Object> getWeatherByCity(String city) {

        try {

            String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);

            String weatherUrl =
                    "https://api.openweathermap.org/data/2.5/weather?q="
                            + encodedCity
                            + "&units=metric&appid=" + apiKey;

            return restTemplate.getForObject(weatherUrl, Map.class);

        } catch (HttpClientErrorException e) {
            return null;
        }
    }

    // 4️⃣ Rain detection logic
    public boolean isRainExpected(Map<String, Object> weatherData) {

        if (weatherData == null) {
            return false;
        }

        // If rain object exists
        if (weatherData.containsKey("rain")) {
            return true;
        }

        // Check weather description
        List<Map<String, Object>> weatherList =
                (List<Map<String, Object>>) weatherData.get("weather");

        if (weatherList != null && !weatherList.isEmpty()) {

            String main =
                    weatherList.get(0).get("main").toString().toLowerCase();

            return main.contains("rain")
                    || main.contains("drizzle")
                    || main.contains("thunderstorm");
        }

        return false;
    }
}*/
/*package com.agroease.agroease.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

@Service
public class RainAlertService {

    @Value("${openweather.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    // ✅ 1) Get lat/lon from place using OpenWeather Geocoding API
    public Map<String, Object> getLatLonFromPlace(String place) {

        String encodedPlace = URLEncoder.encode(place, StandardCharsets.UTF_8);

        String geoUrl = "https://api.openweathermap.org/geo/1.0/direct?q=" + encodedPlace
                + "&limit=1&appid=" + apiKey;

        List<Map<String, Object>> geoResponse = restTemplate.getForObject(geoUrl, List.class);

        if (geoResponse == null || geoResponse.isEmpty()) {
            throw new RuntimeException("Location not found for: " + place);
        }

        return geoResponse.get(0);
    }

    // ✅ 2) Get weather using lat/lon
    public Map<String, Object> getWeatherByLatLon(double lat, double lon) {

        String weatherUrl = "https://api.openweathermap.org/data/2.5/weather?lat=" + lat
                + "&lon=" + lon
                + "&units=metric&appid=" + apiKey;

        return restTemplate.getForObject(weatherUrl, Map.class);
    }

    // ✅ 3) Get weather using city/district name (THIS WAS MISSING)
    public Map<String, Object> getWeatherByCity(String city) {

        String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);

        String weatherUrl = "https://api.openweathermap.org/data/2.5/weather?q=" + encodedCity
                + "&units=metric&appid=" + apiKey;

        return restTemplate.getForObject(weatherUrl, Map.class);
    }

    // ✅ 4) Rain detection logic
    public boolean isRainExpected(Map<String, Object> weatherData) {

        // If "rain" object exists -> rain expected
        if (weatherData.containsKey("rain")) {
            return true;
        }

        // Also check weather description
        List<Map<String, Object>> weatherList = (List<Map<String, Object>>) weatherData.get("weather");
        if (weatherList != null && !weatherList.isEmpty()) {
            String main = weatherList.get(0).get("main").toString().toLowerCase();
            return main.contains("rain") || main.contains("drizzle") || main.contains("thunderstorm");
        }

        return false;
    }
}*/