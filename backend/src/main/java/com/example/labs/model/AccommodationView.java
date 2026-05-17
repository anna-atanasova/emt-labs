package com.example.labs.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

@Entity
@Immutable
@Table(name = "accommodation_view")
@Getter
@NoArgsConstructor
public class AccommodationView {
    @Id
    private Long id;
    private String name;
    private String category;
    private Integer numRooms;
    private String hostFullName;
    private String countryName;
}
