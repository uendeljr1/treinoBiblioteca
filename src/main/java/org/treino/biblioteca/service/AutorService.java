package org.treino.biblioteca.service;

import org.springframework.stereotype.Service;
import org.treino.biblioteca.dto.AutorRequestDTO;
import org.treino.biblioteca.dto.AutorResponseDTO;
import org.treino.biblioteca.entity.Autor;
import org.treino.biblioteca.mapper.AutorMapper;
import org.treino.biblioteca.repository.AutorRepository;

import java.util.List;

@Service
public class AutorService {
    private final AutorRepository repository;

    public AutorService(AutorRepository repository) {
        this.repository = repository;
    }


    public AutorResponseDTO create(AutorRequestDTO dto){
        Autor autor = AutorMapper.toEntity(dto);
        Autor savedAutor = repository.save(autor);
        return AutorMapper.toDto(savedAutor);
    }

    public List<AutorResponseDTO> findAll() {
        return repository.findAll().stream().map(AutorMapper::toDto).toList();
    }

    public AutorResponseDTO findById(Long id){
        Autor autor = repository.findById(id).orElseThrow(() -> new RuntimeException("Autor não encontrado com id: " + id));
        return AutorMapper.toDto(autor);
    }

    public void deleteById(Long id){
        if (!repository.existsById(id)){throw new RuntimeException("Autor não encontrado com id: " + id);}
        repository.deleteById(id);
    }

    public List<AutorResponseDTO> findByNome(String nome){

        List<Autor> autores = repository.findByNomeContainingIgnoreCase(nome);

        return autores.stream().map(AutorMapper::toDto).toList();
    }
}
