package com.moroni.bffagendadortarefas.business.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;

@Schema(description = "Formato padrão das respostas de erro do BFF")
public record ErroDTO(int status, String erro, String mensagem, String caminho, Instant momento) {
}
