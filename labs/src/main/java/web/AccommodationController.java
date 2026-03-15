package web;

import dto.CreateAccommodationDto;
import dto.UpdateAccommodationDto;
import jakarta.validation.Valid;
import model.Accommodation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.AccommodationService;

import java.util.List;

@RestController
@RequestMapping("api/accommodations")
public class AccommodationController {
    private final AccommodationService accommodationService;

    public AccommodationController(AccommodationService accommodationService) {
        this.accommodationService = accommodationService;
    }

    @GetMapping
    public ResponseEntity<List<Accommodation>> findAll() {
        return ResponseEntity.ok(accommodationService.findAll());
    }

    @GetMapping("/{id}")
    public Accommodation findById(@PathVariable Long id) {
        return accommodationService.findById(id);
    }

    @PostMapping("/add")
    public ResponseEntity<Accommodation> create(@RequestBody @Valid CreateAccommodationDto createAccommodationDto) {
        return ResponseEntity.ok(accommodationService.save(createAccommodationDto.getHostId()));
    }

    @PutMapping("/edit/{id}")
    public Accommodation update(
            @PathVariable Long id,
            @RequestBody @Valid CreateAccommodationDto createAccommodationDto) {
        return accommodationService.update(id, createAccommodationDto);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<UpdateAccommodationDto> delete(@PathVariable Long id) {
        return accommodationService.delete(id);
    }

    @PostMapping("/rent/{id}")
    public ResponseEntity<Accommodation> rent(@PathVariable Long id) {
        return ResponseEntity.ok(accommodationService.save(id));
    }
}
