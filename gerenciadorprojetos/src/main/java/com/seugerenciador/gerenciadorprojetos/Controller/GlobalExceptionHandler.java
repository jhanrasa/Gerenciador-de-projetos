package com.seugerenciador.gerenciadorprojetos.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Map;

/**
 * Esta classe é o "Gerente" do restaurante.
 * @ControllerAdvice = "Esteja atento a QUALQUER erro em QUALQUER Controller."
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Este "Handler" (manipulador) é chamado se qualquer método
     * lançar uma SecurityException.
     */
    @ExceptionHandler(SecurityException.class)
    public ResponseEntity<Map<String, String>> handleSecurityException(SecurityException ex) {
        // Retorna uma resposta JSON amigável e o status HTTP 403 (Proibido)
        return ResponseEntity
                .status(HttpStatus.FORBIDDEN) // HTTP 403
                .body(Map.of("erro", ex.getMessage())); // JSON: {"erro": "Acesso negado..."}
    }
    
    /**
     * Este lida com IDs não encontrados (ex: Projeto com ID 999)
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgumentException(IllegalArgumentException ex) {
        // Retorna HTTP 404 (Não Encontrado)
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("erro", ex.getMessage()));
    }
}