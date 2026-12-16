package com.lode.manutencoes.controller;

import com.lode.manutencoes.model.Equipamento;
import com.lode.manutencoes.model.StatusEquipamento;
import com.lode.manutencoes.service.EquipamentoService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/equipamentos")
public class EquipamentoController {

    private final EquipamentoService service;

    public EquipamentoController(EquipamentoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Equipamento> cadastrar(
            @Valid @RequestBody Equipamento equipamento) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.cadastrar(equipamento));
    }

    @GetMapping
    public List<Equipamento> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Equipamento buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Equipamento atualizar(@PathVariable Integer id,
            @Valid @RequestBody Equipamento equipamento) {

        return service.atualizar(id, equipamento);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {
        service.excluir(id);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/status")
    public Equipamento alterarStatus(
            @PathVariable Integer id,
            @RequestParam StatusEquipamento status) {

        return service.alterarStatus(id, status);
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<String> tratarNaoEncontrado(
            NoSuchElementException ex) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ex.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> tratarRequisicaoInvalida(
            IllegalArgumentException ex) {

        return ResponseEntity.badRequest()
                .body(ex.getMessage());
    }
}