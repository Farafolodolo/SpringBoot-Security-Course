package com.biblioteca.biblioteca_app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.biblioteca.biblioteca_app.model.Libros;


@Repository
public interface LibrosRepositorio extends JpaRepository<Libros, Integer> {

}
