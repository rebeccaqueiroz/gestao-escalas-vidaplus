package com.vidaplus.gestao_escalas.repository;

import com.vidaplus.gestao_escalas.entity.Indisponibilidade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IndisponibilidadeRepository extends JpaRepository<Indisponibilidade, Long> {
}