/*package com.agroease.agroease.controller;

import com.agroease.agroease.service.MarketPriceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MarketPriceController {

    @Autowired
    private MarketPriceService service;

    @GetMapping("/market/crops")
    public String cropPrices(Model model) {
        model.addAttribute("prices", service.getCropPrices());
        return "crop-prices";
    }

    @GetMapping("/market/dairy")
    public String dairyPrices(Model model) {
        model.addAttribute("prices", service.getDairyPrices());
        return "dairy-prices";
    }
}*/
package com.agroease.agroease.controller;

import com.agroease.agroease.entity.MarketPrice;
import com.agroease.agroease.repository.MarketPriceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Controller
public class MarketPriceController {

    @Autowired
    private MarketPriceRepository repository;

    @GetMapping("/market/crops")
    public String cropPrices(
            @RequestParam(required = false) String market,
            Model model) {

        LocalDate start = LocalDate.of(2026, 1, 1);
        LocalDate end = LocalDate.of(2026, 12, 31);

        List<MarketPrice> prices;

        if (market == null || market.isBlank()) {
            // Show ALL crop prices for 2026
            prices = repository.findByCategoryIgnoreCaseAndDateBetween(
                    "Crop", start, end
            );
            model.addAttribute("market", "All Markets");
        } else {
            prices = repository.findByCategoryIgnoreCaseAndMarketNameIgnoreCaseAndDateBetween(
                    "Crop", market, start, end
            );
            model.addAttribute("market", market);
        }

        model.addAttribute("prices", prices);
        model.addAttribute("year", 2026);

        return "crop-prices";
    }
}