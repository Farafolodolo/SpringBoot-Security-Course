package com.biblioteca.biblioteca_app.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@Entity
public class Libros {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String titulo, editorial, genero;
    private BigDecimal precio;
    private LocalDate fecha_edicion;

    @ManyToOne
    private Autor autor;
}
