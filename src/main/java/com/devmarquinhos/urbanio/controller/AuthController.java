package com.devmarquinhos.urbanio.controller;

import com.devmarquinhos.urbanio.dto.CitizenLoginDTO;
import com.devmarquinhos.urbanio.dto.CitizenRegisterDTO;
import com.devmarquinhos.urbanio.model.Citizen;
import com.devmarquinhos.urbanio.repository.CitizenRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final CitizenRepository repository;

    public AuthController(CitizenRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/register")
    public ResponseEntity<Citizen> register(@RequestBody CitizenRegisterDTO dto) {
        if (repository.findByEmail(dto.email()).isPresent()) {
            return ResponseEntity.badRequest().build(); // E-mail já existe
        }

        Citizen citizen = new Citizen();
        citizen.setName(dto.name());
        citizen.setEmail(dto.email());
        citizen.setPassword(dto.password());

        return ResponseEntity.status(201).body(repository.save(citizen));
    }

    @PostMapping("/login")
    public ResponseEntity<Citizen> login(@RequestBody CitizenLoginDTO dto) {
        return repository.findByEmail(dto.email())
                .filter(citizen -> citizen.getPassword().equals(dto.password()))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(401).build()); // Não autorizado
    }
}