package com.seugerenciador.gerenciadorprojetos.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "requisitos")
public class Requisito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descricao;

    // Relacionamento: Muitos requisitos pertencem a UMA etapa (subprojeto)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "etapa_id")
    private Subprojeto etapa; // "etapa" é o nosso Subprojeto
    
    // Construtor vazio
    public Requisito() {}
    
    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Subprojeto getEtapa() {
        return etapa;
    }

    public void setEtapa(Subprojeto etapa) {
        this.etapa = etapa;
    }
}