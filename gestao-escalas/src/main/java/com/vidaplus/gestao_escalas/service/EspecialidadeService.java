package com.vidaplus.gestao_escalas.service;

import com.vidaplus.gestao_escalas.entity.Especialidade;
import com.vidaplus.gestao_escalas.repository.EspecialidadeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EspecialidadeService {

    private final EspecialidadeRepository repository;

    public EspecialidadeService(EspecialidadeRepository repository) {
        this.repository = repository;
    }

    public List<Especialidade> listarTodos() {
        return repository.findAll();
    }

    public Especialidade buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Especialidade não encontrada"));
    }

    public Especialidade salvar(Especialidade especialidade) {
        return repository.save(especialidade);
    }

    public Especialidade atualizar(Long id, Especialidade dadosAtualizados) {
        Especialidade especialidade = buscarPorId(id);

        especialidade.setNome(dadosAtualizados.getNome());
        especialidade.setDescricao(dadosAtualizados.getDescricao());
        especialidade.setAtivo(dadosAtualizados.getAtivo());

        return repository.save(especialidade);
    }

    public void excluir(Long id) {
        Especialidade especialidade = buscarPorId(id);
        repository.delete(especialidade);
    }
}