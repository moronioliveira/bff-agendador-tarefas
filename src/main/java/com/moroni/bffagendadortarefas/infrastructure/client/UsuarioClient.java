package com.moroni.bffagendadortarefas.infrastructure.client;

import com.moroni.bffagendadortarefas.business.dto.EnderecoDTO;
import com.moroni.bffagendadortarefas.business.dto.LoginRequestDTO;
import com.moroni.bffagendadortarefas.business.dto.TelefoneDTO;
import com.moroni.bffagendadortarefas.business.dto.UsuarioDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

/** Cliente HTTP do microsserviço de usuário (repo `usuario`). */
@FeignClient(name = "usuario", url = "${usuario.url}")
public interface UsuarioClient {

    @PostMapping("/usuario")
    UsuarioDTO cadastra(@RequestBody UsuarioDTO dto);

    @PostMapping("/usuario/login")
    String login(@RequestBody LoginRequestDTO dto);

    @GetMapping("/usuario")
    UsuarioDTO buscaPorEmail(@RequestParam("email") String email,
                             @RequestHeader("Authorization") String token);

    @PutMapping("/usuario")
    UsuarioDTO atualiza(@RequestBody UsuarioDTO dto,
                        @RequestHeader("Authorization") String token);

    @DeleteMapping("/usuario/{email}")
    void deleta(@PathVariable("email") String email,
                @RequestHeader("Authorization") String token);

    @PostMapping("/usuario/endereco")
    EnderecoDTO cadastraEndereco(@RequestBody EnderecoDTO dto,
                                 @RequestHeader("Authorization") String token);

    @PutMapping("/usuario/endereco")
    EnderecoDTO atualizaEndereco(@RequestBody EnderecoDTO dto, @RequestParam("id") Long id,
                                 @RequestHeader("Authorization") String token);

    @PostMapping("/usuario/telefone")
    TelefoneDTO cadastraTelefone(@RequestBody TelefoneDTO dto,
                                 @RequestHeader("Authorization") String token);

    @PutMapping("/usuario/telefone")
    TelefoneDTO atualizaTelefone(@RequestBody TelefoneDTO dto, @RequestParam("id") Long id,
                                 @RequestHeader("Authorization") String token);
}
