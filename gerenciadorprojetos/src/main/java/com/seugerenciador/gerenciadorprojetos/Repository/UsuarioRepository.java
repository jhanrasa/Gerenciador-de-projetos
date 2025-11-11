package com.seugerenciador.gerenciadorprojetos.Repository;

import com.seugerenciador.gerenciadorprojetos.Model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    // "Encontre um usuário pelo seu login"
    // Usamos Optional porque o usuário pode não existir
    Optional<Usuario> findByLogin(String login);
}