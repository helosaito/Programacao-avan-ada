package com.heloisa.eduada.repositories;

import com.heloisa.eduada.models.TarefaModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<TarefaModel, Long> { }