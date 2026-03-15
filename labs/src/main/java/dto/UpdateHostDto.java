package dto;

import model.Host;

import java.util.List;
import java.util.function.Function;

public record UpdateHostDto(
        Long id,
        String name,
        String surname,
        Long country_id
) {
    public static UpdateHostDto from(Host host) {
        return new UpdateHostDto(
                (Long) host.getId(),
                host.getName(),
                host.getSurname(),
                host.getCountry().getId()
        );
    }

    public static List<UpdateHostDto> from(List<Host> hosts) {
        return hosts.stream().map(UpdateHostDto::from).toList();
    }
}
