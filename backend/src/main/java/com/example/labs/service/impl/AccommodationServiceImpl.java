package com.example.labs.service.impl;

import com.example.labs.dto.CreateAccommodationDto;
import com.example.labs.event.AccommodationRentedEvent;
import com.example.labs.exception.AccommodationNotFoundException;
import com.example.labs.model.Accommodation;
import com.example.labs.model.Host;
import com.example.labs.repository.AccommodationRepo;
import com.example.labs.repository.HostRepo;
import com.example.labs.service.AccommodationService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class AccommodationServiceImpl implements AccommodationService {
    private final AccommodationRepo accommodationRepo;
    private final HostRepo hostRepo;
    private final ApplicationEventPublisher eventPublisher;

    public AccommodationServiceImpl(AccommodationRepo accommodationRepo, HostRepo hostRepo, ApplicationEventPublisher eventPublisher) {
        this.accommodationRepo = accommodationRepo;
        this.hostRepo = hostRepo;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Page<Accommodation> findAll(Pageable pageable) {
        return accommodationRepo.findAll(pageable);
    }

    @Override
    public List<Accommodation> findAll() {
        return accommodationRepo.findAll();
    }

    @Override
    public Optional<Accommodation> findById(Long id) {
        return accommodationRepo.findById(id);
    }

    @Override
    public Optional<Accommodation> findWithDetails(Long id) {
        return accommodationRepo.findWithHostAndCountryById(id);
    }

    @Override
    @Transactional
    public Accommodation create(CreateAccommodationDto dto) {
        Host host = hostRepo.findById(dto.getHostId())
                .orElseThrow(() -> new RuntimeException("Host not found with id: " + dto.getHostId()));
        Accommodation accommodation = new Accommodation();
        accommodation.setName(dto.getName());
        accommodation.setCategory(dto.getCategory());
        accommodation.setCondition(dto.getCondition());
        accommodation.setNumRooms(dto.getNumRooms());
        accommodation.setRented(false);
        accommodation.setHost(host);
        return accommodationRepo.save(accommodation);
    }

    @Override
    @Transactional
    public Optional<Accommodation> update(Long id, CreateAccommodationDto dto) {
        Host host = hostRepo.findById(dto.getHostId())
                .orElseThrow(() -> new RuntimeException("Host not found with id: " + dto.getHostId()));
        return accommodationRepo.findById(id).map(existing -> {
            existing.setName(dto.getName());
            existing.setCategory(dto.getCategory());
            existing.setCondition(dto.getCondition());
            existing.setNumRooms(dto.getNumRooms());
            existing.setHost(host);
            return accommodationRepo.save(existing);
        });
    }

    @Override
    @Transactional
    public Optional<Accommodation> delete(Long id) {
        return accommodationRepo.findById(id).map(acc -> {
            accommodationRepo.delete(acc);
            return acc;
        });
    }

    @Override
    @Transactional
    public Optional<Accommodation> markAsRented(Long id) {
        return accommodationRepo.findById(id).map(acc -> {
            if (acc.getNumRooms() > 0) {
                acc.setNumRooms(acc.getNumRooms() - 1);
            }
            acc.setRented(true);
            Accommodation saved = accommodationRepo.save(acc);
            eventPublisher.publishEvent(new AccommodationRentedEvent(this, saved));
            return saved;
        });
    }
}
