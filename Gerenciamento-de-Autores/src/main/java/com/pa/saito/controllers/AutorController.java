package com.pa.saito.controllers;

import com.pa.saito.models.AutorModel;
import com.pa.saito.repositories.AutorRepository;
import com.pa.saito.services.AutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.bind.annotation.PathVariable;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/autores")
public class AutorController {

    @Autowired
    private AutorService autorService;

    @GetMapping
    public ResponseEntity<List<AutorModel>>findAll(){
        List<AutorModel> autores = autorService.findAll();
        return ResponseEntity.ok(autores);
    }

    @PostMapping
    public ResponseEntity<AutorModel>criarAutor(AutorModel autorModel){
        AutorModel autor = autorService.criarAutor(autorModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(autor.getId()).toUri();
        return ResponseEntity.created(uri).body(autor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?>deletarAutor(Long id) {
        autorService.deletarAutor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public Optional<AutorModel> buscarAutor(@PathVariable Long id) {
        return autorService.buscarAutor(id);
    }

    @GetMapping("/{id}")
    public AutorModel listarAutor(Long id) {
        return autorService.listarAutor(id);
    }
}
