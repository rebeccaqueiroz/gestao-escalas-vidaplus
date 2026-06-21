package com.vidaplus.gestao_escalas.controller;

import com.vidaplus.gestao_escalas.entity.Indisponibilidade;
import com.vidaplus.gestao_escalas.service.IndisponibilidadeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/indisponibilidades")
public class IndisponibilidadeController {

    private final IndisponibilidadeService service;

    public IndisponibilidadeController(IndisponibilidadeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Indisponibilidade> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Indisponibilidade buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping("/profissional/{profissionalId}")
    public Indisponibilidade salvar(
            @PathVariable Long profissionalId,
            @RequestBody Indisponibilidade indisponibilidade) {

        return service.salvar(profissionalId, indisponibilidade);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}