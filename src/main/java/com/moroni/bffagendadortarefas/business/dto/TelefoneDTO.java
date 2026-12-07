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
@Schema(description = "Telefone do usuário")
public class TelefoneDTO {
    private Long id;
    @Schema(example = "999999999")
    private String numero;
    @Schema(example = "86")
    private String ddd;
}
