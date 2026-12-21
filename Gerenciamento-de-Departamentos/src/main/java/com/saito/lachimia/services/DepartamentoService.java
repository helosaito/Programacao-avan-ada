package com.saito.lachimia.services;

import com.saito.lachimia.models.DepartamentoModel;
import com.saito.lachimia.repositories.DepartamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartamentoService {

    @Autowired
    private DepartamentoRepository departamentoRepository;

    public List<DepartamentoModel> findAll() {
        return departamentoRepository.findAll();
    }

    public DepartamentoModel criarDepartamento(DepartamentoModel departamentoModel) {
        return departamentoRepository.save(departamentoModel);
    }

    public Optional<DepartamentoModel> buscarDepartamento(Long id) {
        return departamentoRepository.findById(id);
    }

    public Optional<DepartamentoModel> listarDepartamento(Long id) {
        return departamentoRepository.findById(id);
    }

    public void deletarDepartamento(Long id) {
        departamentoRepository.deleteById(id);
    }
}