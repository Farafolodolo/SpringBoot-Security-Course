package com.biblioteca.biblioteca_app.controllers;

import com.biblioteca.biblioteca_app.Services.AutorService;
import com.biblioteca.biblioteca_app.dto.AutorDTO;
import com.biblioteca.biblioteca_app.model.Autor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/autores")
public class AutorController {
    @Autowired
    private AutorService autorService;

    @GetMapping("/get-list-autores")
    public ResponseEntity<List<Autor>> listaAutores(){
        List<Autor> autores = autorService.listaAutor();
        return new ResponseEntity<>(autores, HttpStatus.OK);
    }

/*    @GetMapping("get-autor")
    public ResponseEntity<Autor> obtenerAutor(@RequestParam int id){
        return autorService.buscaId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }*/

    @GetMapping("/get-autor")
    public ResponseEntity<Autor> obtenerAutor(@RequestParam int id){
        Optional<Autor> autor = autorService.buscaId(id);
        return autor.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<Autor> insertarAutor(@RequestBody Autor autor){
        Autor insertado = autorService.guardar(autor);
        return new ResponseEntity<>(insertado, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Autor> actualizarAutor(@PathVariable int id, @RequestBody Autor autor){
        Optional<Autor> insertado = autorService.actualizar(id,autor);
        return insertado.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarAutor(@PathVariable int id){
        autorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
