package com.agroease.agroease.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long resourceId;
    private Long farmerId;
    private String farmerName;
    private String requiredDate;
    private String deliveryLocation;

    public Booking() {}

    public Booking(Long resourceId, Long farmerId,
                   String requiredDate, String deliveryLocation) {
        this.resourceId = resourceId;
        this.farmerId = farmerId;
        this.requiredDate = requiredDate;
        this.deliveryLocation = deliveryLocation;
    }

    public Long getId() { return id; }
    public Long getResourceId() { return resourceId; }
    public void setResourceId(Long resourceId) { this.resourceId = resourceId; }

    public String getFarmerName() {
        return farmerName;
    }

    public void setFarmerName(String farmerName) {
        this.farmerName = farmerName;
    }
    public Long getFarmerId() { return farmerId; }
    public void setFarmerId(Long farmerId) { this.farmerId = farmerId; }

    public String getRequiredDate() { return requiredDate; }
    public void setRequiredDate(String requiredDate) { this.requiredDate = requiredDate; }

    public String getDeliveryLocation() { return deliveryLocation; }
    public void setDeliveryLocation(String deliveryLocation) { this.deliveryLocation = deliveryLocation; }
}
