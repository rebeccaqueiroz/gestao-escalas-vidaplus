package com.vidaplus.gestao_escalas.repository;

import com.vidaplus.gestao_escalas.entity.Especialidade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EspecialidadeRepository extends JpaRepository<Especialidade, Long> {
}