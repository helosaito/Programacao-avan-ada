package com.eduarda.heloisa.services;

import com.eduarda.heloisa.models.FornecedorModel;
import com.eduarda.heloisa.repositories.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FornecedorService {

    @Autowired
    private FornecedorRepository fornecedorRepository;

    public List<FornecedorModel> findAll() {
        return fornecedorRepository.findAll();
    }

    public FornecedorModel criarFornecedor(FornecedorModel fornecedorModel) {
        return fornecedorRepository.save(fornecedorModel);
    }

    public Optional<FornecedorModel> buscarFornecedor(Long id) {
        return fornecedorRepository.findById(id);
    }

    public Optional<FornecedorModel> listarFornecedor(Long id) {
        return fornecedorRepository.findById(id);
    }

    public void deletarFornecedor(Long id) {
        fornecedorRepository.deleteById(id);
    }
}