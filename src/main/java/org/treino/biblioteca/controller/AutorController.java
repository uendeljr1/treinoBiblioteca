package org.treino.biblioteca.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.treino.biblioteca.dto.AutorRequestDTO;
import org.treino.biblioteca.dto.AutorResponseDTO;
import org.treino.biblioteca.service.AutorService;

import java.util.List;

@RestController
@RequestMapping("/autores")
public class AutorController {
    private final AutorService service;

    public AutorController(AutorService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<AutorResponseDTO>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AutorResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<AutorResponseDTO>> findByNome(@RequestParam String nome){
        return ResponseEntity.ok(service.findByNome(nome));
    }

    @PostMapping
    public ResponseEntity<AutorResponseDTO> create(@Valid @RequestBody AutorRequestDTO dto){
        AutorResponseDTO autor = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(autor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        service.deleteById(id);

        return ResponseEntity.noContent().build();
    }


}
