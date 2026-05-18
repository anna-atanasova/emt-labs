package com.example.labs.web;

import com.example.labs.model.ActivityLog;
import com.example.labs.repository.ActivityLogRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/activity-log")
public class ActivityLogController {
    private final ActivityLogRepo activityLogRepo;

    public ActivityLogController(ActivityLogRepo activityLogRepo) {
        this.activityLogRepo = activityLogRepo;
    }

    @GetMapping
    public ResponseEntity<Page<ActivityLog>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("eventTime").descending());
        return ResponseEntity.ok(activityLogRepo.findAll(pageable));
    }
}
