package com.biblioteca.biblioteca_app.dto;

import com.biblioteca.biblioteca_app.model.Autor;
import com.biblioteca.biblioteca_app.model.Libros;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
public class LibrosDTO{
    private int id;
    private String titulo, editorial, genero;
    private BigDecimal precio;
    private LocalDate fecha_edicion;
    private AutorDTO autorDTO;

    public LibrosDTO(Libros p_libro) {
        this.id = p_libro.getId();
        this.editorial = p_libro.getEditorial();
        this.titulo = p_libro.getTitulo();
        this.genero = p_libro.getGenero();
        this.precio = p_libro.getPrecio();
        this.fecha_edicion = p_libro.getFecha_edicion();
        autorDTO = new AutorDTO(p_libro.getAutor());
    }
}
