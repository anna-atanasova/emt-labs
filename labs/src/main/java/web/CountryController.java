package web;


import dto.CreateCountryDto;
import dto.UpdateCountryDto;
import model.Country;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.CountryService;

import java.util.List;

@RestController
@RequestMapping("api/countries")
public class CountryController {
    private final CountryService countryService;
    private CreateCountryDto createCountryDto;

    public CountryController(CountryService countryService, CreateCountryDto createCountryDto) {
        this.countryService = countryService;
        this.createCountryDto = createCountryDto;
    }

    @GetMapping
    public ResponseEntity<List<Country>> findAll() {
        return ResponseEntity.ok(countryService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Country> findById(@PathVariable Long id) {
        return countryService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ResponseEntity<UpdateCountryDto> create(@RequestBody CreateCountryDto createCountryDto) {
        this.createCountryDto = createCountryDto;
        return ResponseEntity.ok(UpdateCountryDto.from(countryService.create(createCountryDto.toCountry())));
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<Country> update(
            @PathVariable Long id,
            @RequestBody CreateCountryDto createCountryDto) {
        return countryService.update(id, createCountryDto.toCountry())
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Country> delete(@PathVariable Long id) {
        return countryService.delete(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}