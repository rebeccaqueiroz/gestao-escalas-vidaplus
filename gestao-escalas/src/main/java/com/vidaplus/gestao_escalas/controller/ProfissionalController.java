package com.vidaplus.gestao_escalas.controller;

import com.vidaplus.gestao_escalas.entity.Profissional;
import com.vidaplus.gestao_escalas.service.ProfissionalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profissionais")
public class ProfissionalController {

    private final ProfissionalService service;

    public ProfissionalController(ProfissionalService service) {
        this.service = service;
    }

    @GetMapping
    public List<Profissional> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Profissional buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Profissional salvar(@RequestBody Profissional profissional) {
        return service.salvar(profissional);
    }

    @PutMapping("/{id}")
    public Profissional atualizar(@PathVariable Long id, @RequestBody Profissional profissional) {
        return service.atualizar(id, profissional);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }

    @PostMapping("/{profissionalId}/especialidades/{especialidadeId}")
    public Profissional vincularEspecialidade(
            @PathVariable Long profissionalId,
            @PathVariable Long especialidadeId) {

        return service.vincularEspecialidade(profissionalId, especialidadeId);
    }
}