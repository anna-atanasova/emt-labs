package dto;

import model.Country;

import java.util.List;

public record UpdateCountryDto (
        String name,
        String continent
) {
    public static UpdateCountryDto from(Country country) {
        return new UpdateCountryDto(
                country.getName(),
                country.getContinent()
        );
    }

    public static List<UpdateCountryDto> from(List<Country> countries) {
        return countries.stream().map(UpdateCountryDto::from).toList();
    }
}
