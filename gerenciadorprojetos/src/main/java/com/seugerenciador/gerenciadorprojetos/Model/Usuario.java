package com.seugerenciador.gerenciadorprojetos.Model;

import jakarta.persistence.*; // Importante: usar jakarta.persistence
import java.util.List;

@Entity // Diz ao JPA: "Esta classe é uma tabela no banco de dados"
@Table(name = "usuarios") // Define o nome da tabela
public class Usuario {
    
    @Id // Marca este campo como a "Chave Primária" (o ID único)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Diz ao banco para gerar o ID automaticamente
    private Long id;
    
    private String nome;
    
    @Column(unique = true) // O login não pode ser repetido
    private String login;
    
    private String senha;
    
    @Enumerated(EnumType.STRING) // Grava o Enum como texto (ex: "SUPERVISOR")
    private NivelAcesso nivel;
    
    // Relacionamento: Um usuário pode fazer várias entregas
    @OneToMany(mappedBy = "usuarioResponsavel") // "Um" Usuário para "Muitas" Entregas
    private List<RegistroEntrega> entregasFeitas;

    // Construtor vazio (obrigatório para o JPA)
    public Usuario() {}

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getLogin() {
        return login;
    }

    public String getSenha() {
        return senha;
    }

    public NivelAcesso getNivel() {
        return nivel;
    }

    public List<RegistroEntrega> getEntregasFeitas() {
        return entregasFeitas;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public void setNivel(NivelAcesso nivel) {
        this.nivel = nivel;
    }

    public void setEntregasFeitas(List<RegistroEntrega> entregasFeitas) {
        this.entregasFeitas = entregasFeitas;
    }

}