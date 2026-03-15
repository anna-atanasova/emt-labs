package service;

import dto.CreateAccommodationDto;
import dto.UpdateAccommodationDto;
import jakarta.validation.Valid;
import model.Accommodation;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface AccommodationService {
    List<Accommodation> findAll();
    Accommodation findById(Long id);

    @Transactional
    Accommodation save(Accommodation accommodation);

    Accommodation update(Long id, @Valid CreateAccommodationDto updateAccommodationDto);

    ResponseEntity<UpdateAccommodationDto> delete(Long id);
    Accommodation markAsRented(Long id);
}
