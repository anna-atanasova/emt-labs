package com.example.labs.projection;

import com.example.labs.model.Category;

public interface AccommodationBriefProjection {
    Long getId();
    String getName();
    Category getCategory();
    Integer getNumRooms();
}
