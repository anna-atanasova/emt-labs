package dto;

import jakarta.validation.constraints.NotBlank;
import model.Country;
import model.Host;

public class CreateHostDto {
    @NotBlank(message = "Name is mandatory")
    String name;
    String surname;
    Long countryId;
    public Host toHost(Country country) {
        return new Host(name, surname, country);
    }

    public String getName() {
    }

    public String getSurname() {
    }

    public Country getCountry() {
    }
}
