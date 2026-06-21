package com.vidaplus.gestao_escalas.service;

import com.vidaplus.gestao_escalas.entity.Escala;
import com.vidaplus.gestao_escalas.entity.Profissional;
import com.vidaplus.gestao_escalas.repository.EscalaRepository;
import com.vidaplus.gestao_escalas.repository.ProfissionalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EscalaService {

    private final EscalaRepository escalaRepository;
    private final ProfissionalRepository profissionalRepository;

    public EscalaService(EscalaRepository escalaRepository,
                         ProfissionalRepository profissionalRepository) {
        this.escalaRepository = escalaRepository;
        this.profissionalRepository = profissionalRepository;
    }

    public List<Escala> listarTodos() {
        return escalaRepository.findAll();
    }

    public Escala buscarPorId(Long id) {
        return escalaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Escala não encontrada"));
    }

    public Escala salvar(Long profissionalId, Escala escala) {
        Profissional profissional = profissionalRepository.findById(profissionalId)
                .orElseThrow(() -> new RuntimeException("Profissional não encontrado"));

        escala.setProfissional(profissional);

        return escalaRepository.save(escala);
    }

    public void excluir(Long id) {
        Escala escala = buscarPorId(id);
        escalaRepository.delete(escala);
    }
}