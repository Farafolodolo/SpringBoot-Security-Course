package com.biblioteca.biblioteca_app.controllers;

import com.biblioteca.biblioteca_app.Services.AutorService;
import com.biblioteca.biblioteca_app.Services.LibrosService;
import com.biblioteca.biblioteca_app.model.Autor;
import com.biblioteca.biblioteca_app.model.Libros;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/libros")
public class LibrosController {
    @Autowired
    private LibrosService librosService;

    @GetMapping("/get-libros")
    public ResponseEntity<List<Libros>> listaLibros(){
        List<Libros> libros = librosService.librosList();
        return new ResponseEntity<>(libros, HttpStatus.OK);
    }
/*    @GetMapping("get-libro")
    public ResponseEntity<Libros> obtenerLibro(@RequestParam int id){
        return librosService.buscarLibro(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }*/

    @GetMapping("/get-libro")
    public ResponseEntity<Libros> obtenerLibro(@RequestParam int id){
        Optional<Libros> libro = librosService.buscarLibro(id);
        return libro.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<Libros> insertarLibro(@RequestBody Libros libro){
     Libros insertado = librosService.saveLibro(libro);
     return new ResponseEntity<>(insertado, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Libros> actualizarLibro(@PathVariable int id, @RequestBody Libros actualizado){
        Optional<Libros> libroActualizado = librosService.actualizarLibro(id, actualizado);
        return libroActualizado.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarLibro(@PathVariable int id){
        librosService.borrarLibro(id);
        return ResponseEntity.noContent().build();
    }
}
