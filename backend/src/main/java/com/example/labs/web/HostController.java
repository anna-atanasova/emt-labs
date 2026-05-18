package com.example.labs.web;

import com.example.labs.dto.CreateHostDto;
import com.example.labs.dto.UpdateHostDto;
import com.example.labs.model.Host;
import com.example.labs.service.HostService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hosts")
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
    public ResponseEntity<Host> findById(@PathVariable Long id) {
        return hostService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Host> create(@RequestBody @Valid CreateHostDto dto) {
        return ResponseEntity.ok(hostService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Host> update(@PathVariable Long id, @RequestBody @Valid CreateHostDto dto) {
        return hostService.update(id, dto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<UpdateHostDto> delete(@PathVariable Long id) {
        return hostService.delete(id)
                .map(UpdateHostDto::from)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}