package com.example.biblioteca.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LivroController {

    @GetMapping("/livros")
    public String listarLivros() {
        return "Livros disponíveis: Dom Casmurro, O Hobbit, Harry Potter";
    }

    @GetMapping("/livros/popular")
    public String livroPopular() {
        return "Livro mais procurado: O Hobbit";
    }
}