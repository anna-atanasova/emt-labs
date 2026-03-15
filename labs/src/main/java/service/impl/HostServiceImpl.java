package service.impl;

import dto.CreateHostDto;
import exception.HostNotFoundExcepion;
import jakarta.validation.Valid;
import model.Country;
import model.Host;
import org.springframework.stereotype.Service;
import repository.HostRepo;
import service.HostService;

import java.util.List;
import java.util.Optional;
@Service
public class HostServiceImpl implements HostService {
    private final HostRepo hostRepo;

    public HostServiceImpl(HostRepo hostRepo) {
        this.hostRepo = hostRepo;
    }

    @Override
    public List<Host> findAll() {
        return this.hostRepo.findAll();
    }

    @Override
    public Host findById(Long id) {
        return this.hostRepo.findById(id).orElseThrow(() -> new HostNotFoundExcepion("Host not found"));
    }

    @Override
    public Host create(@Valid CreateHostDto host, Country country) {
        return this.hostRepo.save(host.toHost(country));
    }

    @Override
    public Optional<Host> update(Long id, @Valid CreateHostDto host, Country country) {
        return hostRepo.findById(id).map((existingHost) -> {
            existingHost.setName(host.getName());
            existingHost.setSurname(host.getSurname());
            existingHost.setCountry(country);
            return hostRepo.save(existingHost);
        });
    }

    @Override
    public Optional<Host> delete(Long id) {
        Optional<Host> host = hostRepo.findById(id);
        host.ifPresent(hostRepo::delete);
        return host;
    }
}