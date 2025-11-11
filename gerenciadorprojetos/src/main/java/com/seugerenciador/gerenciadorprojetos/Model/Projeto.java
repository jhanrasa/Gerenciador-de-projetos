package com.seugerenciador.gerenciadorprojetos.Model;

import jakarta.persistence.*;
import java.time.LocalDate; // Importar o LocalDate
import java.util.List;

@Entity
@Table(name = "projetos")
public class Projeto {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;
    private String descricao;
    private int tempoEstimadoHoras;
    
    // --- CAMPOS QUE FALTAVAM (Passo 3) ---
    private LocalDate dataInicio;
    private LocalDate dataEntregaPrevista;

    @OneToMany(mappedBy = "projetoPai", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Subprojeto> subprojetos;
    
    // Construtor vazio
    public Projeto() {}

    // --- GETTERS E SETTERS (Todos eles) ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getTempoEstimadoHoras() {
        return tempoEstimadoHoras;
    }

    public void setTempoEstimadoHoras(int tempoEstimadoHoras) {
        this.tempoEstimadoHoras = tempoEstimadoHoras;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataEntregaPrevista() {
        return dataEntregaPrevista;
    }

    public void setDataEntregaPrevista(LocalDate dataEntregaPrevista) {
        this.dataEntregaPrevista = dataEntregaPrevista;
    }

    public List<Subprojeto> getSubprojetos() {
        return subprojetos;
    }

    public void setSubprojetos(List<Subprojeto> subprojetos) {
        this.subprojetos = subprojetos;
    }
}