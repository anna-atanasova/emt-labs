package com.example.labs.web;

import com.example.labs.dto.CreateAccommodationDto;
import com.example.labs.model.Accommodation;
import com.example.labs.projection.AccommodationBriefProjection;
import com.example.labs.projection.AccommodationExtendedProjection;
import com.example.labs.repository.AccommodationRepo;
import com.example.labs.service.AccommodationService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accommodations")
public class AccommodationController {
    private final AccommodationService accommodationService;
    private final AccommodationRepo accommodationRepo;

    public AccommodationController(AccommodationService accommodationService, AccommodationRepo accommodationRepo) {
        this.accommodationService = accommodationService;
        this.accommodationRepo = accommodationRepo;
    }

    @GetMapping
    public ResponseEntity<Page<Accommodation>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return ResponseEntity.ok(accommodationService.findAll(pageable));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Accommodation>> findAll() {
        return ResponseEntity.ok(accommodationService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Accommodation> findById(@PathVariable Long id) {
        return accommodationService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<Accommodation> findWithDetails(@PathVariable Long id) {
        return accommodationService.findWithDetails(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/projections/brief")
    public ResponseEntity<List<AccommodationBriefProjection>> findBrief() {
        return ResponseEntity.ok(accommodationRepo.findAllProjectedBy());
    }

    @GetMapping("/projections/extended")
    public ResponseEntity<List<AccommodationExtendedProjection>> findExtended() {
        return ResponseEntity.ok(accommodationRepo.findAllExtendedProjectedBy());
    }

    @PostMapping
    public ResponseEntity<Accommodation> create(@RequestBody @Valid CreateAccommodationDto dto) {
        return ResponseEntity.ok(accommodationService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Accommodation> update(@PathVariable Long id, @RequestBody @Valid CreateAccommodationDto dto) {
        return accommodationService.update(id, dto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Accommodation> delete(@PathVariable Long id) {
        return accommodationService.delete(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/rent")
    public ResponseEntity<Accommodation> rent(@PathVariable Long id) {
        return accommodationService.markAsRented(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
