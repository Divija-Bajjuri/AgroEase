package com.agroease.agroease.service;

import com.agroease.agroease.entity.MarketPrice;
import com.agroease.agroease.repository.MarketPriceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MarketPriceService {

    private final MarketPriceRepository repository;

    public MarketPriceService(MarketPriceRepository repository) {
        this.repository = repository;
    }

    public List<MarketPrice> get2026CropPricesByMarket(String market) {

        LocalDate start = LocalDate.of(2026, 1, 1);
        LocalDate end   = LocalDate.of(2026, 12, 31);

        return repository.findByCategoryIgnoreCaseAndMarketNameIgnoreCaseAndDateBetween(
                "Crop",
                market,
                start,
                end
        );
    }
}