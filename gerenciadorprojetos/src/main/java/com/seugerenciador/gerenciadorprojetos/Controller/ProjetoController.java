package com.seugerenciador.gerenciadorprojetos.Controller;

import com.seugerenciador.gerenciadorprojetos.DTO.CreateProjetoRequestDTO;
import com.seugerenciador.gerenciadorprojetos.DTO.RegistroEntregaRequestDTO;
import com.seugerenciador.gerenciadorprojetos.Model.Projeto;
import com.seugerenciador.gerenciadorprojetos.Model.RegistroEntrega;
import com.seugerenciador.gerenciadorprojetos.services.CronogramaService;
import com.seugerenciador.gerenciadorprojetos.services.EntregaService;
import com.seugerenciador.gerenciadorprojetos.services.ProjetoService;
import com.seugerenciador.gerenciadorprojetos.DTO.StatusCronograma; // Importar o record
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Esta classe é o "Garçom" (Controlador).
 * Ela expõe nossos serviços para a Web.
 * @RestController = Diz ao Spring que esta classe responde a pedidos web.
 * @RequestMapping("/api") = Todos os "caminhos" (URLs) aqui dentro começam com /api
 */
@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class ProjetoController {

    // 1. Pedir aos "Chefes de Cozinha" (services)
    @Autowired
    private ProjetoService projetoService;

    @Autowired
    private EntregaService entregaService;

    @Autowired
    private CronogramaService cronogramaService;

    // --- ENDPOINTS DE LEITURA (Ambos os níveis podem ver) ---

    /**
     * Endpoint para LISTAR todos os projetos.
     * Caminho: GET http://localhost:8080/api/projetos
     */
    @GetMapping("/projetos")
    public ResponseEntity<List<Projeto>> listarTodosProjetos() {
        // (Precisamos adicionar este método no ProjetoService!)
        List<Projeto> projetos = projetoService.listarTodos();
        return ResponseEntity.ok(projetos);
    }

    /**
     * Endpoint para VER O STATUS de um projeto.
     * Caminho: GET http://localhost:8080/api/projetos/1/status
     */
    @GetMapping("/projetos/{idProjeto}/status")
    public ResponseEntity<StatusCronograma> verStatusProjeto(@PathVariable Long idProjeto) {
        StatusCronograma status = cronogramaService.verificarStatusProjeto(idProjeto);
        return ResponseEntity.ok(status);
    }

    // --- ENDPOINT DO SUPERVISOR ---

    /**
     * Endpoint para CRIAR um novo projeto.
     * Apenas Supervisores.
     * Caminho: POST http://localhost:8080/api/projetos
     */
    @PostMapping("/projetos")
    public ResponseEntity<Projeto> criarProjeto(
            @RequestHeader("X-Usuario-ID") Long idUsuario, // NOSSA SEGURANÇA SIMULADA
            @RequestBody CreateProjetoRequestDTO dto) {      // O "carrinho" de dados JSON

        // 2. O Garçom passa o pedido ao Chefe
        Projeto novoProjeto = projetoService.criarNovoProjeto(
                idUsuario,
                dto.nome(),
                dto.dataPrevista()
        );
        // 3. O Garçom devolve o prato (em JSON)
        return ResponseEntity.status(201).body(novoProjeto);
    }

    // --- ENDPOINT DO OPERACIONAL ---

    /**
     * Endpoint para REGISTRAR uma entrega de material.
     * Operacional ou Supervisor.
     * Caminho: POST http://localhost:8080/api/entregas
     */
    @PostMapping("/entregas")
    public ResponseEntity<RegistroEntrega> registrarEntrega(
            @RequestHeader("X-Usuario-ID") Long idUsuario, // NOSSA SEGURANÇA SIMULADA
            @RequestBody RegistroEntregaRequestDTO dto) {

        RegistroEntrega novoRegistro = entregaService.registrarEntrega(
                idUsuario,
                dto.idSubprojeto(),
                dto.nomeMaterial(),
                dto.quantidade()
        );
        return ResponseEntity.status(201).body(novoRegistro);
    }
}