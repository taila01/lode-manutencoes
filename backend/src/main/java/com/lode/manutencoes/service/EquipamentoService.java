package com.lode.manutencoes.service;

import com.lode.manutencoes.model.Equipamento;
import com.lode.manutencoes.model.StatusEquipamento;
import com.lode.manutencoes.repository.EquipamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class EquipamentoService {

    private final EquipamentoRepository repository;

    public EquipamentoService(EquipamentoRepository repository) {
        this.repository = repository;
    }

    public Equipamento cadastrar(Equipamento equipamento) {
        validarNome(equipamento);

        if (equipamento.getId() != null) {
            throw new IllegalArgumentException("O ID é gerado automaticamente");
        }

        return repository.save(equipamento);
    }

    public List<Equipamento> listar() {
        return repository.findAll();
    }

    public Equipamento buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Equipamento não encontrado"));
    }

    public Equipamento atualizar(Integer id, Equipamento dados) {
        Equipamento equipamento = buscarPorId(id);

        validarNome(dados);

        equipamento.setNome(dados.getNome());
        equipamento.setTipo(dados.getTipo());
        equipamento.setDataInstalacao(dados.getDataInstalacao());
        equipamento.setStatus(dados.getStatus());

        return repository.save(equipamento);
    }

    public void excluir(Integer id) {
        Equipamento equipamento = buscarPorId(id);
        repository.delete(equipamento);
    }

    public Equipamento alterarStatus(Integer id, StatusEquipamento status) {
        Equipamento equipamento = buscarPorId(id);

        if (status == null) {
            throw new IllegalArgumentException("O status é obrigatório");
        }

        equipamento.setStatus(status);

        return repository.save(equipamento);
    }

    private void validarNome(Equipamento equipamento) {
        if (equipamento.getNome() == null ||
                equipamento.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome é obrigatório");
        }
    }
}