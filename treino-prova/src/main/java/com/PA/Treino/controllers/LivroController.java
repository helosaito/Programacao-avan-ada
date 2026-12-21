package com.PA.Treino.controllers;

import com.PA.Treino.models.LivroModel;
import com.PA.Treino.services.LivroService;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

public class LivroController {

    private LivroService livroService;

    public ResponseEntity<List<LivroModel>>finall(){
        List<LivroModel> requeste = livroService.findall();
        return ResponseEntity.ok().body(requeste);
    }

    public ResponseEntity<LivroModel>criarLivro(LivroModel livroModel){
        LivroModel livro = livroService.criarLivro(livroModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(livro).toUri();
        return ResponseEntity.created(uri).body(livro);
    }

    public ResponseEntity<LivroModel>deletarLivro(Long id){
        livroService.deletarLivro(id);
        return ResponseEntity.noContent().build();
    }

    public Optional<LivroModel>buscarLivro(Long id){
        return livroService.buscarLivro(id);
    }

    public LivroModel listarLivro(Long id){
        return livroService.listarLivro(id);
    }
}
