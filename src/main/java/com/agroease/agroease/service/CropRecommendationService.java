package com.agroease.agroease.service;

import com.agroease.agroease.entity.CropRecommendation;
import com.agroease.agroease.repository.CropRecommendationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

import java.util.List;

@Service
public class CropRecommendationService {

    private final RestTemplate restTemplate = new RestTemplate();

    public String getRecommendedCrop(String soilType, String season, double landSize, double rainfall) {

        String url = "http://localhost:5000/predict";

        Map<String, Object> request = new HashMap<>();
        request.put("soil_type", soilType);
        request.put("season", season);
        request.put("land_size", landSize);
        request.put("rainfall", rainfall);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request, headers);

        ResponseEntity<Map> response =
                restTemplate.postForEntity(url, entity, Map.class);

        return response.getBody().get("recommended_crop").toString();
    }
}