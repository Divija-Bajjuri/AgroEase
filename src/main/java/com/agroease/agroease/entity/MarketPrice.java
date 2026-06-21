package com.agroease.agroease.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class MarketPrice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;   // Rice, Milk
    private String category;      // Crop / Dairy
    private double price;
    private String unit;          // kg / liter
    private String marketName;
    private LocalDate date;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public String getMarketName() { return marketName; }
    public void setMarketName(String marketName) { this.marketName = marketName; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}