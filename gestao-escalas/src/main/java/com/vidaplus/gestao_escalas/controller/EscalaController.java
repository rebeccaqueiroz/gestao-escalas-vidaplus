package com.vidaplus.gestao_escalas.controller;

import com.vidaplus.gestao_escalas.entity.Escala;
import com.vidaplus.gestao_escalas.service.EscalaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/escalas")
public class EscalaController {

    private final EscalaService service;

    public EscalaController(EscalaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Escala> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Escala buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping("/profissional/{profissionalId}")
    public Escala salvar(
            @PathVariable Long profissionalId,
            @RequestBody Escala escala) {

        return service.salvar(profissionalId, escala);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}