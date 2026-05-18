package com.example.labs.repository;

import com.example.labs.model.AccommodationStats;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccommodationStatsRepo extends JpaRepository<AccommodationStats, String> {
}
