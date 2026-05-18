package com.example.labs.service.impl;

import com.example.labs.model.Country;
import com.example.labs.repository.CountryRepo;
import com.example.labs.service.CountryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        return countryRepo.findAll();
    }

    @Override
    public Optional<Country> findById(Long id) {
        return countryRepo.findById(id);
    }

    @Override
    @Transactional
    public Country create(Country country) {
        return countryRepo.save(country);
    }

    @Override
    @Transactional
    public Optional<Country> update(Long id, Country country) {
        return countryRepo.findById(id).map(existing -> {
            existing.setName(country.getName());
            existing.setContinent(country.getContinent());
            return countryRepo.save(existing);
        });
    }

    @Override
    @Transactional
    public Optional<Country> delete(Long id) {
        return countryRepo.findById(id).map(existing -> {
            countryRepo.delete(existing);
            return existing;
        });
    }
}
