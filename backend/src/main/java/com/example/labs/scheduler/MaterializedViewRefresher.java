package com.example.labs.scheduler;

import jakarta.persistence.EntityManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class MaterializedViewRefresher {
    private static final Logger log = LoggerFactory.getLogger(MaterializedViewRefresher.class);
    private final EntityManager entityManager;

    public MaterializedViewRefresher(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Scheduled(fixedRateString = "${app.scheduler.refresh-rate:3600000}")
    @Transactional
    public void refreshAccommodationStats() {
        log.info("Refreshing accommodation_stats materialized view");
        entityManager.createNativeQuery("REFRESH MATERIALIZED VIEW accommodation_stats").executeUpdate();
        log.info("accommodation_stats materialized view refreshed successfully");
    }
}
