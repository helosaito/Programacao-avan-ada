package com.spring.sucurity.services;

import com.spring.sucurity.models.PessoaModel;
import com.spring.sucurity.repositories.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PessoaService {

    @Autowired
    PessoaRepository pessoaRepository;

    public List<PessoaModel> findall(){
        return pessoaRepository.findAll();
    }

    public PessoaModel criarPessoa(PessoaModel pessoa){
        return pessoaRepository.save(pessoa);
    }
}
