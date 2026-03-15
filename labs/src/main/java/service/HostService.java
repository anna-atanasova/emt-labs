package service;

import dto.CreateHostDto;
import jakarta.validation.Valid;
import model.Host;

import java.util.List;
import java.util.Optional;

public interface HostService {
    List<model.Host> findAll();

    model.Host findById(Long id);

    model.Host create(@Valid CreateHostDto host);

    Optional<model.Host> update(Long id, @Valid CreateHostDto host);

    Optional<Host> delete(Long id);
}

