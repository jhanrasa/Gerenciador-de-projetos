package com.seugerenciador.gerenciadorprojetos;

import com.seugerenciador.gerenciadorprojetos.Model.NivelAcesso;
import com.seugerenciador.gerenciadorprojetos.Model.Usuario;
import com.seugerenciador.gerenciadorprojetos.Repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean; // Importar

@SpringBootApplication
public class GerenciadorprojetosApplication {

    public static void main(String[] args) {
        SpringApplication.run(GerenciadorprojetosApplication.class, args);
    }
    
    @Bean
    public CommandLineRunner initialData(UsuarioRepository usuarioRepository) {
        return (args) -> {
            
            // Só cria se não existirem (para não duplicar)
            if (usuarioRepository.count() == 0) {
                System.out.println("Criando usuários de teste...");

                // Usuário Supervisor (ID será 1)
                Usuario supervisor = new Usuario();
                supervisor.setNome("Supervisor Mestre");
                supervisor.setLogin("admin");
                supervisor.setSenha("admin123"); // (Em um app real, criptografar!)
                supervisor.setNivel(NivelAcesso.SUPERVISOR);
                usuarioRepository.save(supervisor);

                // Usuário Operacional (ID será 2)
                Usuario operacional = new Usuario();
                operacional.setNome("Operador Silva");
                operacional.setLogin("operador");
                operacional.setSenha("operador123");
                operacional.setNivel(NivelAcesso.OPERACIONAL);
                usuarioRepository.save(operacional);
                
                System.out.println("Usuários criados com IDs 1 (Admin) e 2 (Operador)");
            }
        };
    }
}