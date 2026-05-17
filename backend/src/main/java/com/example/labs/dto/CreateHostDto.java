package com.example.labs.dto;

import com.example.labs.model.Country;
import com.example.labs.model.Host;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateHostDto {
    @NotBlank(message = "Name is mandatory")
    private String name;

    @NotBlank(message = "Surname is mandatory")
    private String surname;

    @NotNull(message = "CountryId is mandatory")
    private Long countryId;

    public Host toHost(Country country) {
        return new Host(name, surname, country);
    }
}
