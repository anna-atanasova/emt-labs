package web;

import dto.CreateHostDto;
import jakarta.validation.Valid;
import model.Host;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.HostService;

import java.util.List;

@RestController
@RequestMapping("api/hosts")
public class HostController {
    private final HostService hostService;

    public HostController(HostService hostService) {
        this.hostService = hostService;
    }

    @GetMapping
    public ResponseEntity<List<Host>> findAll() {
        return ResponseEntity.ok(hostService.findAll());
    }

    @GetMapping("/{id}")
    public Host findById(@PathVariable Long id) {
        return hostService.findById(id);
    }

    @PostMapping("/add")
    public ResponseEntity<Host> create(@RequestBody @Valid CreateHostDto createHostDto) {
        return ResponseEntity.ok(hostService.create(createHostDto));
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<Host> update(
            @PathVariable Long id,
            @RequestBody @Valid CreateHostDto createHostDto) {
        return hostService.update(id, createHostDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Host> delete(@PathVariable Long id) {
        return hostService.delete(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}