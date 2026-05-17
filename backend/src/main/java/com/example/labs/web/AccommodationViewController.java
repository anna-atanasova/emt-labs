package com.example.labs.web;

import com.example.labs.model.AccommodationStats;
import com.example.labs.model.AccommodationView;
import com.example.labs.repository.AccommodationStatsRepo;
import com.example.labs.repository.AccommodationViewRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accommodations")
public class AccommodationViewController {
    private final AccommodationViewRepo viewRepo;
    private final AccommodationStatsRepo statsRepo;

    public AccommodationViewController(AccommodationViewRepo viewRepo, AccommodationStatsRepo statsRepo) {
        this.viewRepo = viewRepo;
        this.statsRepo = statsRepo;
    }

    @GetMapping("/view")
    public ResponseEntity<List<AccommodationView>> getView() {
        return ResponseEntity.ok(viewRepo.findAll());
    }

    @GetMapping("/stats")
    public ResponseEntity<List<AccommodationStats>> getStats() {
        return ResponseEntity.ok(statsRepo.findAll());
    }
}
