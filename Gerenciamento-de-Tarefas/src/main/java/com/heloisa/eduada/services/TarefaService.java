package com.heloisa.eduada.services;

import com.heloisa.eduada.models.TarefaModel;
import com.heloisa.eduada.repositories.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository tarefaRepository;

    public List<TarefaModel> findAll() { return tarefaRepository.findAll(); }

    public TarefaModel criarTarefa(TarefaModel tarefaModel) { return tarefaRepository.save(tarefaModel); }

    public Optional<TarefaModel> buscarTarefa(Long id) { return tarefaRepository.findById(id); }

    public Optional<TarefaModel> listarTarefa(Long id) { return tarefaRepository.findById(id); }

    public void deletarTarefa(Long id) { tarefaRepository.deleteById(id); }
}