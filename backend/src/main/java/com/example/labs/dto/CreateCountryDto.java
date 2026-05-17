package com.example.labs.dto;

import com.example.labs.model.Country;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateCountryDto {
    @NotBlank(message = "Name is mandatory")
    private String name;

    @NotBlank(message = "Continent is mandatory")
    private String continent;

    public Country toCountry() {
        return new Country(name, continent);
    }
}
