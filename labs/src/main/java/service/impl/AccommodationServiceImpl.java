package service.impl;

import dto.CreateAccommodationDto;
import dto.UpdateAccommodationDto;
import exception.AccommodationNotFoundException;
import jakarta.validation.Valid;
import model.Accommodation;
import model.Condition;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import repository.AccommodationRepo;
import service.AccommodationService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AccommodationServiceImpl implements AccommodationService {
    public final AccommodationRepo accommodationRepo;

    public AccommodationServiceImpl(AccommodationRepo accommodationRepo) {
        this.accommodationRepo = accommodationRepo;
    }

    @Override
    public List<Accommodation> findAll() {
        return this.accommodationRepo.findAll();
    }

    @Override
    public Accommodation findById(Long id) {
        return this.accommodationRepo.findById(id).orElseThrow(() -> new AccommodationNotFoundException("Accommodation not found"));
    }

    @Override
    @Transactional
    public Accommodation save(Accommodation accommodation) {
        return this.accommodationRepo.save(accommodation);
    }

    @Override
    @Transactional
    public Accommodation update(Long id, @Valid CreateAccommodationDto updateAccommodationDto) {
        Accommodation existing = accommodationRepo.findById(id).orElseThrow(() -> new AccommodationNotFoundException("Accommodation not found"));

        existing.setName(updateAccommodationDto.getName());
        existing.setCategory(updateAccommodationDto.getCategory());
        existing.setNumRooms(updateAccommodationDto.getNumRooms());
        existing.setHost(updateAccommodationDto.getHostId());
        existing.setUpdatedAt(LocalDateTime.now());

        return accommodationRepo.save(existing);
    }

    @Override
    public ResponseEntity<UpdateAccommodationDto> delete(Long id) {
        Accommodation acc = accommodationRepo.findById(id).orElseThrow(() -> new AccommodationNotFoundException("Cannot delete: Not found"));

        if (acc.getCondition() == Condition.BAD) {
            accommodationRepo.deleteById(id);
        } else {
            throw new IllegalStateException("Only accommodations in BAD condition can be removed.");
        }
        return null;
    }

    @Override
    public Accommodation markAsRented(Long id) {
        Accommodation acc = accommodationRepo.findById(id).orElseThrow(() -> new AccommodationNotFoundException("Accommodation not found"));

        acc.setIsRented(true);
        acc.setUpdatedAt(LocalDateTime.now());
        return accommodationRepo.save(acc);
    }
}
