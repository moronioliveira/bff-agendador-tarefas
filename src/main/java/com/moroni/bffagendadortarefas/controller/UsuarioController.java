package com.moroni.bffagendadortarefas.controller;

import com.moroni.bffagendadortarefas.business.dto.EnderecoDTO;
import com.moroni.bffagendadortarefas.business.dto.LoginRequestDTO;
import com.moroni.bffagendadortarefas.business.dto.TelefoneDTO;
import com.moroni.bffagendadortarefas.business.dto.UsuarioDTO;
import com.moroni.bffagendadortarefas.infrastructure.client.UsuarioClient;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
@Tag(name = "Usuário", description = "Cadastro, login e dados do usuário (encaminha para o serviço `usuario`)")
public class UsuarioController {

    private final UsuarioClient usuarioClient;

    @PostMapping
    @Operation(summary = "Cadastra um usuário", description = "Rota pública. A senha é gravada com BCrypt.")
    @ApiResponse(responseCode = "200", description = "Usuário cadastrado")
    public ResponseEntity<UsuarioDTO> cadastra(@RequestBody UsuarioDTO dto) {
        return ResponseEntity.ok(usuarioClient.cadastra(dto));
    }

    @PostMapping("/login")
    @Operation(summary = "Autentica e devolve o JWT", description = "Rota pública. O token vale 1 hora.")
    @ApiResponse(responseCode = "200", description = "Token no formato `Bearer <jwt>`",
            content = @Content(schema = @Schema(type = "string")))
    public ResponseEntity<String> login(@RequestBody LoginRequestDTO dto) {
        return ResponseEntity.ok(usuarioClient.login(dto));
    }

    @GetMapping
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Busca usuário por e-mail")
    public ResponseEntity<UsuarioDTO> buscaPorEmail(@RequestParam("email") String email,
                                                    @Parameter(hidden = true) @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioClient.buscaPorEmail(email, token));
    }

    @PutMapping
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Atualiza os dados do dono do token")
    public ResponseEntity<UsuarioDTO> atualiza(@RequestBody UsuarioDTO dto,
                                               @Parameter(hidden = true) @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioClient.atualiza(dto, token));
    }

    @DeleteMapping("/{email}")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Remove um usuário pelo e-mail")
    public ResponseEntity<Void> deleta(@PathVariable String email,
                                       @Parameter(hidden = true) @RequestHeader("Authorization") String token) {
        usuarioClient.deleta(email, token);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/endereco")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Cadastra endereço para o dono do token")
    public ResponseEntity<EnderecoDTO> cadastraEndereco(@RequestBody EnderecoDTO dto,
                                                        @Parameter(hidden = true) @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioClient.cadastraEndereco(dto, token));
    }

    @PutMapping("/endereco")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Atualiza um endereço pelo id")
    public ResponseEntity<EnderecoDTO> atualizaEndereco(@RequestBody EnderecoDTO dto, @RequestParam("id") Long id,
                                                        @Parameter(hidden = true) @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioClient.atualizaEndereco(dto, id, token));
    }

    @PostMapping("/telefone")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Cadastra telefone para o dono do token")
    public ResponseEntity<TelefoneDTO> cadastraTelefone(@RequestBody TelefoneDTO dto,
                                                        @Parameter(hidden = true) @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioClient.cadastraTelefone(dto, token));
    }

    @PutMapping("/telefone")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Atualiza um telefone pelo id")
    public ResponseEntity<TelefoneDTO> atualizaTelefone(@RequestBody TelefoneDTO dto, @RequestParam("id") Long id,
                                                        @Parameter(hidden = true) @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioClient.atualizaTelefone(dto, id, token));
    }
}
