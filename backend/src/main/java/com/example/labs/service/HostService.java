package com.example.labs.service;

import com.example.labs.dto.CreateHostDto;
import com.example.labs.model.Country;
import com.example.labs.model.Host;

import java.util.List;
import java.util.Optional;

public interface HostService {
    List<Host> findAll();
    Optional<Host> findById(Long id);
    Host create(CreateHostDto dto);
    Optional<Host> update(Long id, CreateHostDto dto);
    Optional<Host> delete(Long id);
}

