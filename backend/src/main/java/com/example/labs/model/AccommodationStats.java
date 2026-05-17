package com.example.labs.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

@Entity
@Immutable
@Table(name = "accommodation_stats")
@Getter
@NoArgsConstructor
public class AccommodationStats {
    @Id
    private String category;
    private Long totalAccommodations;
    private Long totalRooms;
    private Double avgRooms;
}
