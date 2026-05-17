package com.example.labs.projection;

import com.example.labs.model.Category;

public interface AccommodationExtendedProjection {
    Long getId();
    String getName();
    Category getCategory();
    Integer getNumRooms();
    HostInfo getHost();

    interface HostInfo {
        String getName();
        String getSurname();
        CountryInfo getCountry();

        interface CountryInfo {
            String getName();
        }
    }
}
