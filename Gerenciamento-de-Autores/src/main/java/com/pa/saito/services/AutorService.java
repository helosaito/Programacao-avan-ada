package com.pa.saito.services;

import com.pa.saito.models.AutorModel;
import com.pa.saito.repositories.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {
    private AutorRepository autorRepository;

    public List<AutorModel> findAll() {return autorRepository.findAll();}

    public AutorModel criarAutor(AutorModel autor) {return autorRepository.save(autor);}

    public AutorModel listarAutor(Long id) {return autorRepository.findById(id).get();}

    public AutorModel buscarAutor(Long id) {return autorRepository.findById(id).get();}

    public void deletarAutor(Long id) {autorRepository.deleteById(id);}
}
