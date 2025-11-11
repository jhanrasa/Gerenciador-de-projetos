package com.seugerenciador.gerenciadorprojetos.Repository;

import com.seugerenciador.gerenciadorprojetos.Model.Projeto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// Nós dizemos: "Spring, crie um balcão de atendimento (Repository) para a
// tabela 'Projeto', cuja chave primária (ID) é do tipo 'Long'."
public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
    
    // A MÁGICA: O Spring Boot vai LER o nome deste método
    // e escrever o código SQL para nós automaticamente.
    // "Encontre todos os projetos ordenados pelo nome"
    List<Projeto> findAllByOrderByNomeAsc();
    
    // "Encontre um projeto pelo nome exato"
    Projeto findByNome(String nome);
}