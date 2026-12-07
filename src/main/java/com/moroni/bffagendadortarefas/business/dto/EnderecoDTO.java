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
@Schema(description = "Endereço do usuário")
public class EnderecoDTO {
    private Long id;
    @Schema(example = "Rua das Flores")
    private String rua;
    @Schema(example = "120")
    private Long numero;
    @Schema(example = "Apto 4")
    private String complemento;
    @Schema(example = "Teresina")
    private String cidade;
    @Schema(example = "PI")
    private String estado;
    @Schema(example = "64000000")
    private String cep;
}
