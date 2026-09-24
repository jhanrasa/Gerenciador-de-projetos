package com.seugerenciador.gerenciadorprojetos.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "observacoes")
public class Observacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT") // Permite textos mais longos
    private String texto;

    // Relacionamento: Muitas observações pertencem a UMA etapa
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "etapa_id")
    private Subprojeto etapa;
    
    // Construtor vazio
    public Observacao() {}
    
    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public Subprojeto getEtapa() {
        return etapa;
    }

    public void setEtapa(Subprojeto etapa) {
        this.etapa = etapa;
    }
}