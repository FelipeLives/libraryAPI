package com.felipedaniel.bibliotecaAPI2Round.repository;

import com.felipedaniel.bibliotecaAPI2Round.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AutorRepository extends JpaRepository<Autor, UUID> {
}
