package service.impl;

import dto.CreateCountryDto;
import model.Country;
import org.springframework.stereotype.Service;
import repository.CountryRepo;
import service.CountryService;

import java.util.List;
import java.util.Optional;
@Service
public class CountryServiceImpl implements CountryService {
    private final CountryRepo countryRepo;

    public CountryServiceImpl(CountryRepo countryRepo) {
        this.countryRepo = countryRepo;
    }

    @Override
    public List<Country> findAll() {
        return this.countryRepo.findAll();
    }

    @Override
    public Optional<Country> findById(Long id) {
        return this.countryRepo.findById(id);
    }

    @Override
    public Country create(Country country) {
        return this.countryRepo.save(country);
    }

    @Override
    public Optional<Country> update(Long id, Country country) {
        return countryRepo.findById(id).map((existingCountry) -> {
                    existingCountry.setName(country.getName());
                    existingCountry.setContinent(country.getContinent());
                    return countryRepo.save(country);
                });
    }

    @Override
    public Optional<Country> delete(Long id) {
        Optional<Country> country = countryRepo.findById(id);
        country.ifPresent(countryRepo::delete);
        return country;
    }
}
