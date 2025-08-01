package com.biblioteca.biblioteca_app.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/view/control")
public class ViewBibliotecaController {

    @GetMapping("/biblioteca")
    public String showBiblioteca(){
        return "Biblioteca";
    }
}
