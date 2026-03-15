package dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import model.Country;
import model.Host;
@Getter
public class CreateHostDto {
    @NotBlank(message = "Name is mandatory")
    String name;
    @NotBlank(message = "Surname is mandatory")
    String surname;
    @NotBlank(message = "CountryId is mandatory")
    Long countryId;
    public Host toHost(Country country) {
        return new Host(name, surname, country);
    }
}
