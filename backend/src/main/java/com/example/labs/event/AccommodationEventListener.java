package com.example.labs.event;

import com.example.labs.model.ActivityLog;
import com.example.labs.model.Accommodation;
import com.example.labs.repository.ActivityLogRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AccommodationEventListener {
    private static final Logger log = LoggerFactory.getLogger(AccommodationEventListener.class);
    private final ActivityLogRepo activityLogRepo;

    public AccommodationEventListener(ActivityLogRepo activityLogRepo) {
        this.activityLogRepo = activityLogRepo;
    }

    @EventListener
    public void handleAccommodationRented(AccommodationRentedEvent event) {
        Accommodation acc = event.getAccommodation();
        log.info("Accommodation rented: {} (id={})", acc.getName(), acc.getId());

        ActivityLog entry = new ActivityLog(null, acc.getName(), LocalDateTime.now(), "RENTED");
        activityLogRepo.save(entry);

        if (acc.getNumRooms() == 0) {
            log.warn("Accommodation '{}' is now fully occupied (numRooms=0)", acc.getName());
            ActivityLog fullyOccupied = new ActivityLog(null, acc.getName(), LocalDateTime.now(), "FULLY_OCCUPIED");
            activityLogRepo.save(fullyOccupied);
        }
    }
}
