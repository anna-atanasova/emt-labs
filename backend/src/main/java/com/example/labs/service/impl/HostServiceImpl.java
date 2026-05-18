package com.example.labs.service.impl;

import com.example.labs.dto.CreateHostDto;
import com.example.labs.exception.HostNotFoundExcepion;
import com.example.labs.model.Country;
import com.example.labs.model.Host;
import com.example.labs.repository.CountryRepo;
import com.example.labs.repository.HostRepo;
import com.example.labs.service.HostService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class HostServiceImpl implements HostService {
    private final HostRepo hostRepo;
    private final CountryRepo countryRepo;

    public HostServiceImpl(HostRepo hostRepo, CountryRepo countryRepo) {
        this.hostRepo = hostRepo;
        this.countryRepo = countryRepo;
    }

    @Override
    public List<Host> findAll() {
        return hostRepo.findAll();
    }

    @Override
    public Optional<Host> findById(Long id) {
        return hostRepo.findById(id);
    }

    @Override
    @Transactional
    public Host create(CreateHostDto dto) {
        Country country = countryRepo.findById(dto.getCountryId())
                .orElseThrow(() -> new RuntimeException("Country not found with id: " + dto.getCountryId()));
        return hostRepo.save(dto.toHost(country));
    }

    @Override
    @Transactional
    public Optional<Host> update(Long id, CreateHostDto dto) {
        Country country = countryRepo.findById(dto.getCountryId())
                .orElseThrow(() -> new RuntimeException("Country not found with id: " + dto.getCountryId()));
        return hostRepo.findById(id).map(existing -> {
            existing.setName(dto.getName());
            existing.setSurname(dto.getSurname());
            existing.setCountry(country);
            return hostRepo.save(existing);
        });
    }

    @Override
    @Transactional
    public Optional<Host> delete(Long id) {
        return hostRepo.findById(id).map(existing -> {
            hostRepo.delete(existing);
            return existing;
        });
    }
}