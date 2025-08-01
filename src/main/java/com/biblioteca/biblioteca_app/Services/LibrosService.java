package com.biblioteca.biblioteca_app.Services;

import com.biblioteca.biblioteca_app.model.Autor;
import com.biblioteca.biblioteca_app.model.Libros;
import com.biblioteca.biblioteca_app.repositories.LibrosRepositorio;
import jakarta.persistence.ManyToOne;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class LibrosService {
    @Autowired
    private LibrosRepositorio libroRepo;

    public List<Libros> librosList(){
        return libroRepo.findAll();
    }

    public Optional<Libros> buscarLibro(int id){
        return libroRepo.findById(id);
    }

    public Libros saveLibro(Libros libro){
        return libroRepo.save(libro);
    }

    public Optional<Libros> actualizarLibro(int id, Libros actualiza){
        return libroRepo.findById(id).map(libroExiste->{
            if(actualiza.getTitulo() != null) libroExiste.setTitulo(actualiza.getTitulo());
            if (actualiza.getEditorial() != null) libroExiste.setEditorial(actualiza.getEditorial());
            if(actualiza.getGenero() != null) libroExiste.setGenero(actualiza.getGenero());
            if(actualiza.getPrecio() != null) libroExiste.setPrecio(actualiza.getPrecio());
            if(actualiza.getFecha_edicion() != null) libroExiste.setFecha_edicion(actualiza.getFecha_edicion());
            if(actualiza.getAutor() != null) libroExiste.setAutor(actualiza.getAutor());
            return libroRepo.save(libroExiste);
        });
    }

    public void borrarLibro(int id) {
        if (!libroRepo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Libro no encontrado");
        }
        libroRepo.deleteById(id);
    }

    public Optional<Autor> obtenerAutorDeLibro(int id){
        return libroRepo.findById(id).map(Libros::getAutor);
    }
}
