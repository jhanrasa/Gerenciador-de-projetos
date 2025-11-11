package com.seugerenciador.gerenciadorprojetos.Repository;

import com.seugerenciador.gerenciadorprojetos.Model.RegistroEntrega;
import org.springframework.data.jpa.repository.JpaRepository;

// Isto cria o "balcão de atendimento" para a tabela RegistroEntrega
public interface RegistroEntregaRepository extends JpaRepository<RegistroEntrega, Long> {
    
    // Podemos adicionar buscas personalizadas aqui mais tarde, se necessário
    
}