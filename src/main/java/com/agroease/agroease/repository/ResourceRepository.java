package com.agroease.agroease.repository;

import com.agroease.agroease.entity.AgroResource;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResourceRepository extends JpaRepository<AgroResource, Long> {

    // CASE-INSENSITIVE search
    List<AgroResource> findByCategoryIgnoreCase(String category);
}
