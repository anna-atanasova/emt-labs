package service;

import dto.CreateHostDto;
import jakarta.validation.Valid;
import model.Country;
import model.Host;

import java.util.List;
import java.util.Optional;

public interface HostService {
    List<model.Host> findAll();

    model.Host findById(Long id);

    model.Host create(@Valid CreateHostDto host , Country country);

    Optional<model.Host> update(Long id, @Valid CreateHostDto host, Country country);

    Optional<Host> delete(Long id);
}

