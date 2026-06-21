/*package com.agroease.agroease.repository;

import com.agroease.agroease.entity.MarketPrice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MarketPriceRepository extends JpaRepository<MarketPrice, Long> {

    List<MarketPrice> findByCategory(String category);
}*/
package com.agroease.agroease.repository;

import com.agroease.agroease.entity.MarketPrice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface MarketPriceRepository extends JpaRepository<MarketPrice, Long> {

    List<MarketPrice> findByCategoryIgnoreCaseAndDateBetween(
            String category,
            LocalDate start,
            LocalDate end
    );

    List<MarketPrice> findByCategoryIgnoreCaseAndMarketNameIgnoreCaseAndDateBetween(
            String category,
            String marketName,
            LocalDate start,
            LocalDate end
    );
}