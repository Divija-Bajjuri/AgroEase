package com.agroease.agroease.repository;

import com.agroease.agroease.entity.CropRecommendation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CropRecommendationRepository
        extends JpaRepository<CropRecommendation, Long> {

    List<CropRecommendation> findBySoilTypeAndSeason(String soilType, String season);
}