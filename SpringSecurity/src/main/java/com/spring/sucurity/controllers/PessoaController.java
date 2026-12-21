package com.spring.sucurity.controllers;


import com.spring.sucurity.models.PessoaModel;
import com.spring.sucurity.services.PessoaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/pessoas")
public class PessoaController {

    @Autowired
    private PessoaService pessoaService;

    @GetMapping
    public List<PessoaModel> findall(){
        return pessoaService.findall();
    }

    @PostMapping
    public PessoaModel criarPessoa(@RequestBody PessoaModel pessoa){
        return pessoaService.criarPessoa(pessoa);
    }
}
