package com.moroni.bffagendadortarefas.infrastructure.client;

import com.moroni.bffagendadortarefas.business.dto.StatusNotificacaoEnum;
import com.moroni.bffagendadortarefas.business.dto.TarefasDTO;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

/** Cliente HTTP do microsserviço de agendamento (repo `agendador-tarefas`). */
@FeignClient(name = "agendador-tarefas", url = "${agendador.url}")
public interface TarefasClient {

    @PostMapping("/tarefas")
    TarefasDTO gravaTarefa(@RequestBody TarefasDTO dto,
                           @RequestHeader("Authorization") String token);

    @GetMapping("/tarefas")
    List<TarefasDTO> buscaTarefasDoUsuario(@RequestHeader("Authorization") String token);

    @GetMapping("/tarefas/eventos")
    List<TarefasDTO> buscaPorPeriodo(@RequestParam("dataInicial") String dataInicial,
                                     @RequestParam("dataFinal") String dataFinal,
                                     @RequestHeader("Authorization") String token);

    @PutMapping("/tarefas")
    TarefasDTO atualiza(@RequestBody TarefasDTO dto, @RequestParam("id") String id,
                        @RequestHeader("Authorization") String token);

    @PatchMapping("/tarefas")
    TarefasDTO alteraStatus(@RequestParam("status") StatusNotificacaoEnum status,
                            @RequestParam("id") String id,
                            @RequestHeader("Authorization") String token);

    @DeleteMapping("/tarefas")
    void deleta(@RequestParam("id") String id,
                @RequestHeader("Authorization") String token);
}
