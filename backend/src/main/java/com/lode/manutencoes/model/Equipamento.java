package com.lode.manutencoes.model;

import java.time.LocalDate;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "equipamentos")
public class Equipamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "O nome é obrigatório")
    @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;

    @NotBlank(message = "O tipo é obrigatório")
    @Size(max = 50, message = "O tipo deve ter no máximo 50 caracteres")
    @Column(nullable = false, length = 50)
    private String tipo;

    @NotNull(message = "A data de instalação é obrigatória")
    @Column(nullable = false)
    private LocalDate dataInstalacao;

    @NotNull(message = "O status é obrigatório")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusEquipamento status;

    public Equipamento() {
    }

    public Equipamento(String nome, String tipo,
                    LocalDate dataInstalacao,
                    StatusEquipamento status) {

        this.nome = nome;
        this.tipo = tipo;
        this.dataInstalacao = dataInstalacao;
        this.status = status;
    }

    public Integer getId() {
        return this.id;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return this.tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDate getDataInstalacao() {
        return this.dataInstalacao;
    }

    public void setDataInstalacao(LocalDate dataInstalacao) {
        this.dataInstalacao = dataInstalacao;
    }

    public StatusEquipamento getStatus() {
        return this.status;
    }

    public void setStatus(StatusEquipamento status) {
        this.status = status;
    }
}
