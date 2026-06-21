package com.agroease.agroease.controller;

import com.agroease.agroease.service.RainAlertService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class RainAlertController {

    private final RainAlertService rainAlertService;

    public RainAlertController(RainAlertService rainAlertService) {
        this.rainAlertService = rainAlertService;
    }

    // Open rain alert page
    @GetMapping("/rain-alert")
    public String rainAlertPage() {
        return "rain-alert";
    }

    // Get rain alert using GPS location
    @GetMapping("/rain-alert-location")
    public String getRainAlert(
            @RequestParam double lat,
            @RequestParam double lon,
            Model model) {

        try {

            Map<String, Object> weatherData =
                    rainAlertService.getWeatherByLatLon(lat, lon);

            if (weatherData == null) {
                model.addAttribute("error", "Weather data not available.");
                return "rain-alert";
            }

            Object mainObj = weatherData.get("main");

            if (!(mainObj instanceof Map)) {
                model.addAttribute("error", "Weather structure invalid.");
                return "rain-alert";
            }

            Map<String, Object> main = (Map<String, Object>) mainObj;

            double temp =
                    Double.parseDouble(main.get("temp").toString());

            int humidity =
                    Integer.parseInt(main.get("humidity").toString());

            boolean rain =
                    rainAlertService.isRainExpected(weatherData);

            model.addAttribute("temp", temp);
            model.addAttribute("humidity", humidity);
            model.addAttribute("rainExpected", rain);

        } catch (Exception e) {

            e.printStackTrace();

            model.addAttribute("error",
                    "Unable to fetch weather for your location.");
        }

        return "rain-alert";
    }
}
/*package com.agroease.agroease.controller;

import com.agroease.agroease.service.RainAlertService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class RainAlertController {

    private final RainAlertService rainAlertService;

    public RainAlertController(RainAlertService rainAlertService) {
        this.rainAlertService = rainAlertService;
    }

    @GetMapping("/rain-alert")
    public String showRainAlerts(
            @RequestParam(required = false) String district,
            @RequestParam(required = false) String village,
            Model model) {

        model.addAttribute("rainExpected", false);

        if (district == null || district.trim().isEmpty()) {
            return "rain-alert";
        }

        String place = district.trim() + ",IN";

        if (village != null && !village.trim().isEmpty()) {
            place = village.trim() + "," + district.trim() + ",IN";
        }

        try {

            Map<String, Object> locationData =
                    rainAlertService.getLatLonFromPlace(place);

            Map<String, Object> weatherData;

            if (locationData != null) {

                double lat = Double.parseDouble(locationData.get("lat").toString());
                double lon = Double.parseDouble(locationData.get("lon").toString());

                weatherData = rainAlertService.getWeatherByLatLon(lat, lon);

            } else {

                weatherData = rainAlertService.getWeatherByCity(place);
            }

            if (weatherData == null) {
                throw new RuntimeException("Weather data not found");
            }

            Map<String, Object> main = (Map<String, Object>) weatherData.get("main");

            double temp = Double.parseDouble(main.get("temp").toString());
            int humidity = Integer.parseInt(main.get("humidity").toString());

            boolean rain = rainAlertService.isRainExpected(weatherData);

            model.addAttribute("district", district);
            model.addAttribute("village", village);
            model.addAttribute("place", place);

            model.addAttribute("temp", temp);
            model.addAttribute("humidity", humidity);
            model.addAttribute("weatherData", weatherData);
            model.addAttribute("rainExpected", rain);

        } catch (Exception e) {

            model.addAttribute("error",
                    "Weather not found. Please check spelling or try a nearby city.");
        }

        return "rain-alert";
    }
}*/
/*package com.agroease.agroease.controller;
//package com.agroease.agroease.controller;

import com.agroease.agroease.service.RainAlertService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class RainAlertController {

    private final RainAlertService rainAlertService;

    public RainAlertController(RainAlertService rainAlertService) {
        this.rainAlertService = rainAlertService;
    }

    @GetMapping("/rain-alert")
    public String showRainAlerts(
            @RequestParam(required = false) String district,
            @RequestParam(required = false) String village,
            Model model) {

        model.addAttribute("rainExpected", false);

        if (district == null || district.trim().isEmpty()) {
            return "rain-alert";
        }

        try {

            String place;

            // If village exists → try village + district
            if (village != null && !village.trim().isEmpty()) {
                place = village.trim() + "," + district.trim() + ",IN";
            } else {
                place = district.trim() + ",IN";
            }

            Map<String, Object> weatherData;

            try {

                // Try geocoding first
                Map<String, Object> locationData = rainAlertService.getLatLonFromPlace(place);

                if (locationData == null) {
                    throw new RuntimeException("Location not found");
                }

                double lat = Double.parseDouble(locationData.get("lat").toString());
                double lon = Double.parseDouble(locationData.get("lon").toString());

                weatherData = rainAlertService.getWeatherByLatLon(lat, lon);

            } catch (Exception geoError) {

                // fallback to district only
                weatherData = rainAlertService.getWeatherByCity(district.trim() + ",IN");
            }

            if (weatherData == null || weatherData.get("main") == null) {
                throw new RuntimeException("Weather data not found");
            }

            Map<String, Object> main = (Map<String, Object>) weatherData.get("main");

            double temp = Double.parseDouble(main.get("temp").toString());
            int humidity = Integer.parseInt(main.get("humidity").toString());

            boolean rain = rainAlertService.isRainExpected(weatherData);

            model.addAttribute("district", district);
            model.addAttribute("village", village);
            model.addAttribute("place", place);

            model.addAttribute("temp", temp);
            model.addAttribute("humidity", humidity);
            model.addAttribute("weatherData", weatherData);
            model.addAttribute("rainExpected", rain);

        } catch (Exception e) {

            model.addAttribute("error", "Weather not found. Please check spelling or try a nearby city.");
        }

        return "rain-alert";
    }
}*/
/*import com.agroease.agroease.service.RainAlertService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class RainAlertController {

    private final RainAlertService rainAlertService;

    public RainAlertController(RainAlertService rainAlertService) {
        this.rainAlertService = rainAlertService;
    }

    @GetMapping("/rain-alert")
    public String showRainAlerts(
            @RequestParam(required = false) String district,
            @RequestParam(required = false) String village,
            Model model) {

        // Prevent Thymeleaf null errors
        model.addAttribute("rainExpected", false);

        // If user didn't enter district, show only the form page
        if (district == null || district.trim().isEmpty()) {
            return "rain-alert";
        }

        // Build place string
        String place = district.trim();
        if (village != null && !village.trim().isEmpty()) {
            place = village.trim() + ", " + district.trim();
        }

        // Add country for better matching
        place = place + ", IN";

        try {
            Map<String, Object> weatherData;

            // Try Geocoding (village+district) -> lat/lon -> weather
            try {
                Map<String, Object> locationData = rainAlertService.getLatLonFromPlace(place);

                double lat = Double.parseDouble(locationData.get("lat").toString());
                double lon = Double.parseDouble(locationData.get("lon").toString());

                weatherData = rainAlertService.getWeatherByLatLon(lat, lon);

            } catch (Exception geoError) {
                // Fallback: District only weather
                weatherData = rainAlertService.getWeatherByCity(district.trim() + ",IN");
            }

            Map<String, Object> main = (Map<String, Object>) weatherData.get("main");
            double temp = Double.parseDouble(main.get("temp").toString());
            int humidity = Integer.parseInt(main.get("humidity").toString());

            boolean rain = rainAlertService.isRainExpected(weatherData);

            model.addAttribute("district", district);
            model.addAttribute("village", village);
            model.addAttribute("place", place);

            model.addAttribute("temp", temp);
            model.addAttribute("humidity", humidity);
            model.addAttribute("weatherData", weatherData);
            model.addAttribute("rainExpected", rain);

        } catch (Exception e) {
            model.addAttribute("error", "Weather not found. Please check spelling or try a nearby city.");
        }

        return "rain-alert";
    }
}*/