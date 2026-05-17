package com.example.labs.dto;

import com.example.labs.model.Host;

import java.util.List;

public record UpdateHostDto(
        Long id,
        String name,
        String surname,
        Long countryId
) {
    public static UpdateHostDto from(Host host) {
        return new UpdateHostDto(
                host.getId(),
                host.getName(),
                host.getSurname(),
                host.getCountry() != null ? host.getCountry().getId() : null
        );
    }

    public static List<UpdateHostDto> from(List<Host> hosts) {
        return hosts.stream().map(UpdateHostDto::from).toList();
    }
}
