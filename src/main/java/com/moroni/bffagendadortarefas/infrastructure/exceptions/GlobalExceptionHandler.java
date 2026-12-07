package com.moroni.bffagendadortarefas.infrastructure.exceptions;

import com.moroni.bffagendadortarefas.business.dto.ErroDTO;
import feign.FeignException;
import jakarta.servlet.http.HttpServletRequest;
import java.time.Instant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** Tratamento global de erros: respostas sempre no formato {@link ErroDTO}. */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /** Erro devolvido por um microsserviço: preserva o status HTTP original. */
    @ExceptionHandler(FeignException.class)
    public ResponseEntity<ErroDTO> handleFeign(FeignException e, HttpServletRequest req) {
        // status -1 = falha de conexão (serviço fora do ar)
        if (e.status() < 0) {
            return resposta(HttpStatus.BAD_GATEWAY, "Serviço indisponível", "Não foi possível falar com o serviço de destino", req);
        }
        HttpStatusCode status = HttpStatusCode.valueOf(e.status());
        String mensagem = switch (e.status()) {
            case 401, 403 -> "Token ausente, inválido ou expirado, ou ação não permitida";
            case 404 -> "Recurso não encontrado";
            case 409 -> "Conflito: o recurso já existe";
            default -> "Erro ao processar a requisição no serviço de destino";
        };
        return ResponseEntity.status(status)
                .body(new ErroDTO(e.status(), HttpStatus.valueOf(e.status()).getReasonPhrase(), mensagem, req.getRequestURI(), Instant.now()));
    }

    @ExceptionHandler(MissingRequestHeaderException.class)
    public ResponseEntity<ErroDTO> handleHeaderAusente(MissingRequestHeaderException e, HttpServletRequest req) {
        return resposta(HttpStatus.UNAUTHORIZED, "Não autenticado", "Envie o header Authorization: Bearer <token>", req);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroDTO> handleGenerico(Exception e, HttpServletRequest req) {
        log.error("Erro inesperado em {}", req.getRequestURI(), e);
        return resposta(HttpStatus.INTERNAL_SERVER_ERROR, "Erro interno", "Erro inesperado no BFF", req);
    }

    private ResponseEntity<ErroDTO> resposta(HttpStatus status, String erro, String msg, HttpServletRequest req) {
        return ResponseEntity.status(status)
                .body(new ErroDTO(status.value(), erro, msg, req.getRequestURI(), Instant.now()));
    }
}
