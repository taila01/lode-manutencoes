package com.lode.manutencoes.repository;

import com.lode.manutencoes.model.Equipamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipamentoRepository
        extends JpaRepository<Equipamento, Integer> {

}
