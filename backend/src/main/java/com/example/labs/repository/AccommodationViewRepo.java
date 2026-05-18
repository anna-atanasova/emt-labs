package com.example.labs.repository;

import com.example.labs.model.AccommodationView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccommodationViewRepo extends JpaRepository<AccommodationView, Long> {
}
