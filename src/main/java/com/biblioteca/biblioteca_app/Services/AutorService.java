package com.biblioteca.biblioteca_app.Services;

import com.biblioteca.biblioteca_app.model.Autor;
import com.biblioteca.biblioteca_app.repositories.AutorRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class AutorService {
    @Autowired
    private AutorRepositorio autorRepo;

    public List<Autor> listaAutor(){
        return autorRepo.findAll();
    }

    //Se hace opcional en caso de que se mande un Id que no exista en la base de datos
    public Optional<Autor> buscaId(int id){
        return autorRepo.findById(id);
    }

    public Autor guardar(Autor autor){
        return autorRepo.save(autor);
    }

    public Optional<Autor> actualizar(int id, Autor actualiza) {
        return autorRepo.findById(id).map(autorExiste -> {
            if(actualiza.getNombre() != null) autorExiste.setNombre(actualiza.getNombre());
            if(actualiza.getApellido() != null) autorExiste.setApellido(actualiza.getApellido());
            if(actualiza.getTelefono() != null) autorExiste.setTelefono(actualiza.getTelefono());
            return autorRepo.save(autorExiste);
        });
    }


    public void eliminar(int id){
        if(!autorRepo.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor no encontrado");
        }
        autorRepo.deleteById(id);
    }


}
