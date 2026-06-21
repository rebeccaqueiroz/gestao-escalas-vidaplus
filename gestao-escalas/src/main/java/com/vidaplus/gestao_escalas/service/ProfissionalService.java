package com.vidaplus.gestao_escalas.service;

import com.vidaplus.gestao_escalas.entity.Profissional;
import com.vidaplus.gestao_escalas.repository.ProfissionalRepository;
import org.springframework.stereotype.Service;
import com.vidaplus.gestao_escalas.entity.Especialidade;
import com.vidaplus.gestao_escalas.repository.EspecialidadeRepository;

import java.util.List;


@Service
public class ProfissionalService {

    private final ProfissionalRepository repository;
    private final EspecialidadeRepository especialidadeRepository;

    public ProfissionalService(
            ProfissionalRepository repository,
            EspecialidadeRepository especialidadeRepository) {

        this.repository = repository;
        this.especialidadeRepository = especialidadeRepository;
    }

    public List<Profissional> listarTodos() {
        return repository.findAll();
    }

    public Profissional buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profissional não encontrado"));
    }

    public Profissional salvar(Profissional profissional) {
        return repository.save(profissional);
    }

    public Profissional atualizar(Long id, Profissional dadosAtualizados) {
        Profissional profissional = buscarPorId(id);

        profissional.setNome(dadosAtualizados.getNome());
        profissional.setCpf(dadosAtualizados.getCpf());
        profissional.setTelefone(dadosAtualizados.getTelefone());
        profissional.setEmail(dadosAtualizados.getEmail());
        profissional.setRegistroProfissional(dadosAtualizados.getRegistroProfissional());
        profissional.setTipoProfissional(dadosAtualizados.getTipoProfissional());
        profissional.setAtivo(dadosAtualizados.getAtivo());

        return repository.save(profissional);
    }

    public void excluir(Long id) {
        Profissional profissional = buscarPorId(id);
        repository.delete(profissional);
    }

    public Profissional vincularEspecialidade(Long profissionalId, Long especialidadeId) {

        Profissional profissional = buscarPorId(profissionalId);

        Especialidade especialidade = especialidadeRepository.findById(especialidadeId)
                .orElseThrow(() -> new RuntimeException("Especialidade não encontrada"));

        profissional.getEspecialidades().add(especialidade);

        return repository.save(profissional);
    }

}