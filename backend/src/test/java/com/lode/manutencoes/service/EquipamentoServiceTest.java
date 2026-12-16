package com.lode.manutencoes.service;

import com.lode.manutencoes.model.Equipamento;
import com.lode.manutencoes.model.StatusEquipamento;
import com.lode.manutencoes.repository.EquipamentoRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EquipamentoServiceTest {

    private EquipamentoRepository repository;
    private EquipamentoService service;

    @BeforeEach
    void configurar() {
        repository = mock(EquipamentoRepository.class);
        service = new EquipamentoService(repository);
    }

    @Test
    void naoDeveCadastrarEquipamentoSemNome() {
        Equipamento equipamento = new Equipamento(
            "",
            "Bomba",
            LocalDate.of(2026, 12, 1),
            StatusEquipamento.OPERACIONAL
        );

        IllegalArgumentException excecao = assertThrows(
            IllegalArgumentException.class,
            () -> service.cadastrar(equipamento)
        );

        assertEquals("O nome é obrigatório", excecao.getMessage());

        verify(repository, never()).save(any());
    }

    @Test
    void deveAlterarStatusDoEquipamento() {
        Equipamento equipamento = new Equipamento(
            "Bomba Submersa",
            "Bomba",
            LocalDate.of(2026, 12, 1),
            StatusEquipamento.OPERACIONAL
        );

        when(repository.findById(1))
            .thenReturn(Optional.of(equipamento));

        when(repository.save(equipamento))
            .thenReturn(equipamento);

        Equipamento resultado = service.alterarStatus(
            1,
            StatusEquipamento.CRITICO
        );

        assertEquals(StatusEquipamento.CRITICO, resultado.getStatus());

        verify(repository).findById(1);
        verify(repository).save(equipamento);
    }
}
