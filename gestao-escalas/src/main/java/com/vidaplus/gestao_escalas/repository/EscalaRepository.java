package com.vidaplus.gestao_escalas.repository;

import com.vidaplus.gestao_escalas.entity.Escala;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EscalaRepository extends JpaRepository<Escala, Long> {
}