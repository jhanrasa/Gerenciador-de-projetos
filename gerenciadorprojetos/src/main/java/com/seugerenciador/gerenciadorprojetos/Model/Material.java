package com.seugerenciador.gerenciadorprojetos.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "materiais")
public class Material {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nomeItem;
    private int quantidadeNecessaria;

    // Relacionamento: "Muitos" Materiais para "Um" Subprojeto
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subprojeto_id")
    private Subprojeto subprojetoDono;
    
    // Construtor vazio
    public Material() {

    }

    public Long getId() {
        return id;
    }

    public String getNomeItem() {
        return nomeItem;
    }

    public int getQuantidadeNecessaria() {
        return quantidadeNecessaria;
    }

    public Subprojeto getSubprojetoDono() {
        return subprojetoDono;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNomeItem(String nomeItem) {
        this.nomeItem = nomeItem;
    }

    public void setQuantidadeNecessaria(int quantidadeNecessaria) {
        this.quantidadeNecessaria = quantidadeNecessaria;
    }

    public void setSubprojetoDono(Subprojeto subprojetoDono) {
        this.subprojetoDono = subprojetoDono;
    }

    
}