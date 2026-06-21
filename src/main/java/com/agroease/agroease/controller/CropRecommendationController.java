package com.agroease.agroease.controller;

import com.agroease.agroease.service.CropRecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CropRecommendationController {

    @Autowired
    private CropRecommendationService cropRecommendationService;

    @GetMapping("/crop-recommendation")
    public String showForm() {
        return "crop-recommendation";
    }

    @PostMapping("/crop/recommend")
    public String recommendCrop(
            @RequestParam String soilType,
            @RequestParam String season,
            @RequestParam double landSize,
            @RequestParam double rainfall,
            Model model) {

        String crop = cropRecommendationService
                .getRecommendedCrop(soilType, season, landSize, rainfall);

        model.addAttribute("crop", crop);
        return "result";
    }
}