package com.agroease.agroease.controller;

import com.agroease.agroease.entity.Booking;
import com.agroease.agroease.repository.BookingRepository;
import com.agroease.agroease.repository.ResourceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BookingController {

    @Autowired
    private ResourceRepository repository;

    @Autowired
    private BookingRepository bookingRepository;

    // ===============================
    // SAVE BOOKING TO DATABASE
    // ===============================
    @PostMapping("/book-resource")
    public String bookResource(
            @RequestParam Long resourceId,
            @RequestParam String farmerName,
            @RequestParam String mobile,
            @RequestParam String location,
            @RequestParam String requiredDate
    ) {

        // Temporary farmer ID (can improve later)
        Long farmerId = 1L;

        Booking booking = new Booking();
        booking.setResourceId(resourceId);
        booking.setFarmerName(farmerName);
        booking.setFarmerId(farmerId);
        booking.setDeliveryLocation(location);
        booking.setRequiredDate(requiredDate);

        bookingRepository.save(booking);

        // ✅ Redirect back to dashboard
        return "redirect:/dashboard";
    }
}