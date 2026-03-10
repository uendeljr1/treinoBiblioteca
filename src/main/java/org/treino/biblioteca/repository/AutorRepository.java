package org.treino.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.treino.biblioteca.entity.Autor;

import java.util.List;

public interface AutorRepository extends JpaRepository<Autor,Long> {

    List<Autor>findByNomeContainingIgnoreCase(String nome);

}
