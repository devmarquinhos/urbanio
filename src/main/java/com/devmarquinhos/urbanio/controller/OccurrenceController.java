package com.devmarquinhos.urbanio.controller;

import com.devmarquinhos.urbanio.dto.OccurrenceRequestDTO;
import com.devmarquinhos.urbanio.model.Occurrence;
import com.devmarquinhos.urbanio.model.enums.OccurrenceStatus;
import com.devmarquinhos.urbanio.repository.OccurrenceRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/occurrences")
@CrossOrigin(origins = "*")
public class OccurrenceController {

    private final OccurrenceRepository repository;

    public OccurrenceController(OccurrenceRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Occurrence> registerOccurrence(@RequestBody OccurrenceRequestDTO dto) {
        Occurrence occurrence = new Occurrence();
        occurrence.setTitle(dto.title());
        occurrence.setDescription(dto.description());
        occurrence.setCategory(dto.category());
        occurrence.setAddress(dto.address());
        occurrence.setNeighborhood(dto.neighborhood());
        occurrence.setCity(dto.city());
        occurrence.setLatitude(dto.latitude());
        occurrence.setLongitude(dto.longitude());
        occurrence.setImage(dto.image());
        occurrence.setCitizenId(dto.citizenId());

        Occurrence saved = repository.save(occurrence);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<Occurrence>> listOccurrences() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Occurrence> getOccurrenceDetails(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Occurrence> updateStatus(
            @PathVariable Long id,
            @RequestParam OccurrenceStatus status) {

        return repository.findById(id).map(occurrence -> {
            occurrence.setStatus(status);
            repository.save(occurrence);
            return ResponseEntity.ok(occurrence);
        }).orElse(ResponseEntity.notFound().build());
    }
}
