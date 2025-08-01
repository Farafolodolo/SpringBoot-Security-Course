package com.biblioteca.biblioteca_app.repositories;

import com.biblioteca.biblioteca_app.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AutorRepositorio extends JpaRepository<Autor, Integer> {
}
