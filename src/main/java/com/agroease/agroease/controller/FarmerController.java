package com.agroease.agroease.controller;

import com.agroease.agroease.entity.Farmer;
import com.agroease.agroease.service.FarmerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/farmers")
public class FarmerController {

    private final FarmerService farmerService;

    public FarmerController(FarmerService farmerService) {
        this.farmerService = farmerService;
    }

    @PostMapping
    public Farmer addFarmer(@RequestBody Farmer farmer) {
        return farmerService.saveFarmer(farmer);
    }

    @GetMapping
    public List<Farmer> getFarmers() {
        return farmerService.getAllFarmers();
    }
}