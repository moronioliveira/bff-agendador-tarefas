package com.moroni.bffagendadortarefas.business.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Dados de cadastro e de consulta do usuário")
public class UsuarioDTO {
    @Schema(example = "Ana Souza")
    private String nome;
    @Schema(example = "ana@exemplo.com")
    private String email;
    @Schema(example = "senha-forte-123")
    private String senha;
    private List<EnderecoDTO> enderecos;
    private List<TelefoneDTO> telefone;
}
