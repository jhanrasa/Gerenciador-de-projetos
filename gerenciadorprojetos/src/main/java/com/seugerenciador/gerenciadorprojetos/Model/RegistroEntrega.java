package com.seugerenciador.gerenciadorprojetos.Model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "registros_entrega")
public class RegistroEntrega {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private int quantidadeEntregue;
    private LocalDateTime dataHoraEntrega;

    // Vamos guardar o nome do material, ou ligar ao objeto Material?
    // Por enquanto, vamos guardar o nome para simplificar.
    private String nomeMaterialEntregue; 
    
    // Relacionamento: "Muitos" Registros para "Um" Usuário
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuarioResponsavel;
    
    // Relacionamento: "Muitos" Registros para "Um" Subprojeto
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subprojeto_id")
    private Subprojeto subprojetoDestino;
    
    // Construtor vazio
    public RegistroEntrega() {

    }
    
    public Long getId() {
        return id;
    }

    public int getQuantidadeEntregue() {
        return quantidadeEntregue;
    }

    public LocalDateTime getDataHoraEntrega() {
        return dataHoraEntrega;
    }

    public String getNomeMaterialEntregue() {
        return nomeMaterialEntregue;
    }

    public Usuario getUsuarioResponsavel() {
        return usuarioResponsavel;
    }

    public Subprojeto getSubprojetoDestino() {
        return subprojetoDestino;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setQuantidadeEntregue(int quantidadeEntregue) {
        this.quantidadeEntregue = quantidadeEntregue;
    }

    public void setDataHoraEntrega(LocalDateTime dataHoraEntrega) {
        this.dataHoraEntrega = dataHoraEntrega;
    }

    public void setNomeMaterialEntregue(String nomeMaterialEntregue) {
        this.nomeMaterialEntregue = nomeMaterialEntregue;
    }

    public void setUsuarioResponsavel(Usuario usuarioResponsavel) {
        this.usuarioResponsavel = usuarioResponsavel;
    }

    public void setSubprojetoDestino(Subprojeto subprojetoDestino) {
        this.subprojetoDestino = subprojetoDestino;
    }

    // Método útil para quando criamos um registro
    @PrePersist // Antes de salvar no BD, execute este método
    public void prePersist() {
        this.dataHoraEntrega = LocalDateTime.now(); // Garante a data e hora exatas
    }
}