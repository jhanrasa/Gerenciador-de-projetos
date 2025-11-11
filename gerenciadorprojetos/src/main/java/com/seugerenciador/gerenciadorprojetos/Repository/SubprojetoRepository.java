package com.seugerenciador.gerenciadorprojetos.Repository;

import com.seugerenciador.gerenciadorprojetos.Model.Subprojeto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubprojetoRepository extends JpaRepository<Subprojeto, Long> {
    // Podemos adicionar métodos de busca aqui depois
}