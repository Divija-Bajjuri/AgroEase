package com.agroease.agroease.controller;

import com.agroease.agroease.entity.AgroResource;
import com.agroease.agroease.repository.ResourceRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class DashboardController {

    private final ResourceRepository resourceRepository;

    public DashboardController(ResourceRepository resourceRepository) {
        this.resourceRepository = resourceRepository;
    }

    // ✅ Dashboard page ONLY
    @GetMapping("/dashboard")
    public String dashboard(
            @RequestParam(required = false) String category,
            Model model) {

        List<AgroResource> resources;

        if (category != null && !category.isEmpty()) {
            resources = resourceRepository.findByCategoryIgnoreCase(category);
            model.addAttribute("selectedCat", category);
        } else {
            resources = resourceRepository.findAll();
            model.addAttribute("selectedCat", "All");
        }

        model.addAttribute("resources", resources);
        return "dashboard";
    }
}