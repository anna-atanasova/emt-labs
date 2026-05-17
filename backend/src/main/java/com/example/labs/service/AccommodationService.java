package com.example.labs.service;

import com.example.labs.dto.CreateAccommodationDto;
import com.example.labs.model.Accommodation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface AccommodationService {
    Page<Accommodation> findAll(Pageable pageable);
    List<Accommodation> findAll();
    Optional<Accommodation> findById(Long id);
    Optional<Accommodation> findWithDetails(Long id);
    Accommodation create(CreateAccommodationDto dto);
    Optional<Accommodation> update(Long id, CreateAccommodationDto dto);
    Optional<Accommodation> delete(Long id);
    Optional<Accommodation> markAsRented(Long id);
}
