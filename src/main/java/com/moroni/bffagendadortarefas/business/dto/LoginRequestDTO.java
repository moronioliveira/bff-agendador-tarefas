package com.moroni.bffagendadortarefas.business.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Credenciais para obter o JWT")
public class LoginRequestDTO {
    @Schema(example = "ana@exemplo.com")
    private String email;
    @Schema(example = "senha-forte-123")
    private String senha;
}
