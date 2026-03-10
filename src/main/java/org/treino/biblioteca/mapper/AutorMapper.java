package org.treino.biblioteca.mapper;

import org.treino.biblioteca.dto.AutorRequestDTO;
import org.treino.biblioteca.dto.AutorResponseDTO;
import org.treino.biblioteca.entity.Autor;

public class AutorMapper {

    public static AutorResponseDTO toDto(Autor autor){
        return new AutorResponseDTO(autor.getId(), autor.getNome());
    }

    public static Autor toEntity(AutorRequestDTO dto){
        return new Autor(dto.nome());
    }
}
