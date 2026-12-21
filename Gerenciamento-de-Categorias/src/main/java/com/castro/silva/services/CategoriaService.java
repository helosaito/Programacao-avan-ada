package com.castro.silva.services;

import com.castro.silva.models.CategoriaModel;
import com.castro.silva.repositories.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<CategoriaModel> findAll() {
        return categoriaRepository.findAll();
    }

    public CategoriaModel criarCategoria(CategoriaModel categoriaModel) {
        return categoriaRepository.save(categoriaModel);
    }

    public Optional<CategoriaModel> buscarCategoria(Long id) {
        return categoriaRepository.findById(id);
    }

    public CategoriaModel listarCategoria(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));
    }

    public void deletarCategoria(Long id) {
        categoriaRepository.deleteById(id);
    }
}