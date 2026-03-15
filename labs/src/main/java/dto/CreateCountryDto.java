package dto;

import jakarta.validation.constraints.NotBlank;
import model.Country;

public class CreateCountryDto {
    @NotBlank(message = "Name is mandatory")
    String name;
    String continent;
    public Country toCountry() {
        return new Country(name, continent);
    }
}
