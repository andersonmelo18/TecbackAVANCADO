package br.uniesp.si.techback.controller;

import br.uniesp.si.techback.model.Genero;
import lombok.Generated;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/generos")
@Slf4j
public class GeneroController {

    private static List<Genero> lista = new ArrayList<>();

    @PostMapping
    public String criar() {
        return ("ENDPOINT CRIAR para inclusão DE GENERO via post");
    }
    @GetMapping
    public String listar() {
        return "Listar";
    }
    @PutMapping
    public List<Genero> atualizar() {
        return lista;
    }
    @DeleteMapping
    public String deletar() {
        return "Deletar";
    }
}

