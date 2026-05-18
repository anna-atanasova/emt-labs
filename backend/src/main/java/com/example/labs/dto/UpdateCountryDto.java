package com.example.labs.dto;

import com.example.labs.model.Country;

import java.util.List;

public record UpdateCountryDto(
        Long id,
        String name,
        String continent
) {
    public static UpdateCountryDto from(Country country) {
        return new UpdateCountryDto(
                country.getId(),
                country.getName(),
                country.getContinent()
        );
    }

    public static List<UpdateCountryDto> from(List<Country> countries) {
        return countries.stream().map(UpdateCountryDto::from).toList();
    }
}
