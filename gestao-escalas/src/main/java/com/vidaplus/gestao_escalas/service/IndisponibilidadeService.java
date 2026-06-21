package com.vidaplus.gestao_escalas.service;

import com.vidaplus.gestao_escalas.entity.Indisponibilidade;
import com.vidaplus.gestao_escalas.entity.Profissional;
import com.vidaplus.gestao_escalas.repository.IndisponibilidadeRepository;
import com.vidaplus.gestao_escalas.repository.ProfissionalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IndisponibilidadeService {

    private final IndisponibilidadeRepository indisponibilidadeRepository;
    private final ProfissionalRepository profissionalRepository;

    public IndisponibilidadeService(
            IndisponibilidadeRepository indisponibilidadeRepository,
            ProfissionalRepository profissionalRepository) {
        this.indisponibilidadeRepository = indisponibilidadeRepository;
        this.profissionalRepository = profissionalRepository;
    }

    public List<Indisponibilidade> listarTodos() {
        return indisponibilidadeRepository.findAll();
    }

    public Indisponibilidade buscarPorId(Long id) {
        return indisponibilidadeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Indisponibilidade não encontrada"));
    }

    public Indisponibilidade salvar(Long profissionalId, Indisponibilidade indisponibilidade) {
        Profissional profissional = profissionalRepository.findById(profissionalId)
                .orElseThrow(() -> new RuntimeException("Profissional não encontrado"));

        indisponibilidade.setProfissional(profissional);

        return indisponibilidadeRepository.save(indisponibilidade);
    }

    public void excluir(Long id) {
        Indisponibilidade indisponibilidade = buscarPorId(id);
        indisponibilidadeRepository.delete(indisponibilidade);
    }
}